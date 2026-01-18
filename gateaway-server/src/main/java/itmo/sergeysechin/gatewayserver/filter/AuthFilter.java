package itmo.sergeysechin.gatewayserver.filter;

import itmo.sergeysechin.gatewayserver.util.JwtService;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;

@Component
public class AuthFilter extends AbstractGatewayFilterFactory<AuthFilter.Config> {
    /*
    @Override
    public GatewayFilter apply(Object config) {
        return (((exchange, chain) -> {
            if (routeValidator.isSecured.test(exchange.getRequest())) {
                if (!exchange.getRequest().getHeaders().containsKey(HttpHeaders.AUTHORIZATION)){
                    throw new RuntimeException("missing auth header");
                }
                String auth = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

                if (auth != null && auth.startsWith("Bearer ")) {
                    auth = auth.substring("Bearer ".length());
                }

                try {
                    jwtService.validateToken(auth);
                } catch (Exception e) {
                    throw new RuntimeException("Unauthorized");
                }
            }
            return chain.filter(exchange);
        }));
    }
     */
    private final RouteValidator routeValidator;
    private final JwtService jwtService;

    public AuthFilter(RouteValidator routeValidator, JwtService jwtService){
        super(Config.class);
        this.routeValidator = routeValidator;
        this.jwtService = jwtService;
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> exchange.getPrincipal().flatMap(p -> chain.filter(exchange)).switchIfEmpty(
                Mono.defer(() -> {
                    var request = exchange.getRequest();

                    if (!routeValidator.isSecured.test(request)) {
                        return chain.filter(exchange);
                    }

                    var authHeader = request.getHeaders().getFirst(HttpHeaders.AUTHORIZATION);
                    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                        return unauthorized(exchange, "Missing or invalid Authorization header");
                    }

                    var token = authHeader.substring("Bearer ".length()).trim();
                    if (token.isEmpty()) {
                        return unauthorized(exchange, "Empty bearer token");
                    }

                    try {
                        var claims = jwtService.validateAndGetClaims(token);
                        // при желании можно прокинуть subject/roles вниз как заголовки
                        var mutated = exchange.getRequest().mutate()
                                .header("X-User-Name", claims.getSubject())
                                .build();
                        return chain.filter(exchange.mutate().request(mutated).build());
                    } catch (IllegalArgumentException e) {
                        return forbidden(exchange, "Invalid or expired token");
                    }
                })
        );
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange, String message) {
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        exchange.getResponse().getHeaders().set(HttpHeaders.WWW_AUTHENTICATE, "Bearer");
        var bytes = message.getBytes(StandardCharsets.UTF_8);
        return exchange.getResponse().writeWith(Mono.just(exchange.getResponse()
                .bufferFactory().wrap(bytes)));
    }

    private Mono<Void> forbidden(ServerWebExchange exchange, String message) {
        exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
        var bytes = message.getBytes(StandardCharsets.UTF_8);
        return exchange.getResponse().writeWith(Mono.just(exchange.getResponse()
                .bufferFactory().wrap(bytes)));
    }

    public static class Config {}
}
