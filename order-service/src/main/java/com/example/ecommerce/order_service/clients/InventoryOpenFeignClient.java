package com.example.ecommerce.order_service.clients;

import com.example.ecommerce.order_service.dto.OrderRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "inventory-service",path = "/inventory",url = "${INVENTORY_SERVICE_URL:}")
public interface InventoryOpenFeignClient {

    @PutMapping("/products/reduce-stocks")
    ResponseEntity<Double> reduceStock(@RequestBody OrderRequestDto orderRequestDto);
}
