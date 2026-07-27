package com.example.ecommerce.inventory_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value = "order-service",path = "/orders",url = "${order-service-url}")
public interface OrderClient {

    @GetMapping("/core/helloOrders")
    String helloOrders();
}
