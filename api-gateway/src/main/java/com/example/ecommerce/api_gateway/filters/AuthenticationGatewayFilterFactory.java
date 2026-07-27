package com.example.ecommerce.api_gateway.filters;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.ArrayList;

@Component
@Slf4j
public class AuthenticationGatewayFilterFactory extends AbstractGatewayFilterFactory<AuthenticationGatewayFilterFactory.Config> {

    public  AuthenticationGatewayFilterFactory(){
        super(AuthenticationGatewayFilterFactory.Config.class);
    }

    @Override
    public GatewayFilter apply(Config config) {
        return new GatewayFilter() {

            @Override
            public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

                ArrayList<Integer>
//                log.info("Authentication Filter");
//                if(!config.enabled)  // Authentication Not Enabled
//                    return chain.filter(exchange);
//
//
//               String headers = exchange.getRequest().getHeaders().get("Authorization").getFirst();
//               String token = headers.split("Bearer ")[1];
//
//               if(headers == null){
//                   exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//                   return exchange.getResponse().setComplete();
//               }

               // Verify the Jwt Token
                // Get the userId
                Long userId = 1l;



                ServerHttpRequest mutatedRequest = exchange.getRequest()
                        .mutate()
                        .header("X-User-Id", userId.toString())
                        .build();

                ServerWebExchange mutatedExchange = exchange.mutate()
                        .request(mutatedRequest)
                        .build();

                return chain.filter(mutatedExchange);
            }
        };
    }

    @Data
    public static class Config{
        private boolean enabled;
    }
}
