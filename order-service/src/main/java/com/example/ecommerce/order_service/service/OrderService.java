package com.example.ecommerce.order_service.service;

import com.example.ecommerce.order_service.clients.InventoryOpenFeignClient;
import com.example.ecommerce.order_service.dto.OrderRequestDto;
import com.example.ecommerce.order_service.dto.OrderRequestItemDto;
import com.example.ecommerce.order_service.entity.Order;
import com.example.ecommerce.order_service.entity.OrderItem;
import com.example.ecommerce.order_service.entity.OrderStatus;
import com.example.ecommerce.order_service.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    
    private final ModelMapper modelMapper;
    private final OrderRepository orderRepository;
    private final InventoryOpenFeignClient inventoryOpenFeignClient;

    public List<OrderRequestDto> getAllOrders() {
        log.info("Fetching all orders");
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(order -> modelMapper.map(order, OrderRequestDto.class)).toList();
    }

    public OrderRequestDto getOrderById(Long id) {
        log.info("Fetching order with ID: {}", id);
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        return modelMapper.map(order, OrderRequestDto.class);
    }

    @Retry(name = "inventoryRetry",fallbackMethod = "createOrderFallback")
    @CircuitBreaker(name = "inventoryCircuitBreaker", fallbackMethod = "createOrderFallback")
    @RateLimiter(name = "inventoryRateLimiter",fallbackMethod = "createOrderFallback")
    public  OrderRequestDto createOrder(OrderRequestDto request) {

        log.info("Calling the CreateOrder Method");
        Double totalPrice = inventoryOpenFeignClient.reduceStock(request).getBody();

        Order order=Order.builder()
                .orderStatus(OrderStatus.CONFIRM)
                .build();
        List<OrderItem> orderItemList=new ArrayList<>();

        for(OrderRequestItemDto orderRequestItemDto : request.getItems()){

            Long productId=orderRequestItemDto.getProductId();
            Integer quantity = orderRequestItemDto.getQuantity();

            orderItemList.add(  OrderItem.builder()
                            .productId(productId)
                            .quantity(quantity)
                            .order(order)
                    .build());
        }

        order.setItems(orderItemList);

        order.setTotalPrice(totalPrice);
        order = orderRepository.save(order);

        return modelMapper.map(order,OrderRequestDto.class);

    }

    public  OrderRequestDto createOrderFallback(OrderRequestDto request,Throwable throwable) {
        log.error("Fallback occured due to : {}",throwable.getMessage());
        return new OrderRequestDto();
    }
}
