/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author WAFAco
 */
@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("dept_dashboard", r -> r.path("/departments-dashboard/**")
                .filters(f -> f.addRequestHeader(
                "X-GATEWAY-KEY", "library-gateway"))
                .uri("lb://department-book-service"))
//         -------------------------------------
                .route("department", r -> r.path("/departments/**")
                .filters(f -> f.addRequestHeader(
                "X-GATEWAY-KEY", "library-gateway"))
                .uri("lb://department-book-service"))
//         -------------------------------------                
                .route("books_dashboard", r -> r.path("/books-dashboard/**")
                .filters(f -> f.addRequestHeader("X-GATEWAY-KEY", "library-gateway"))
                .uri("lb://catalog-book-service"))
//         -------------------------------------                
                .route("catalog", r -> r.path("/books/**")
                .filters(f -> f.addRequestHeader(
                "X-GATEWAY-KEY", "library-gateway"))
                .uri("lb://catalog-book-service"))
//         -------------------------------------                
                .route("circ_dashboard", r -> r.path("/circulations-dashboard/**")
                .filters(f -> f.addRequestHeader("X-GATEWAY-KEY", "library-gateway"))
                .uri("lb://circulation-service"))
//         -------------------------------------                
                .route("circulation", r -> r.path("/circulations/**")
                .filters(f -> f.addRequestHeader(
                "X-GATEWAY-KEY", "library-gateway"))
                .uri("lb://circulation-service"))
                .build();
    }
}
