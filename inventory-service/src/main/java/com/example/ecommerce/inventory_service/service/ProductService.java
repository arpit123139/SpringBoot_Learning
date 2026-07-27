package com.example.ecommerce.inventory_service.service;

import com.example.ecommerce.inventory_service.dto.OrderRequestDto;
import com.example.ecommerce.inventory_service.dto.OrderRequestItemDto;
import com.example.ecommerce.inventory_service.dto.ProductDto;
import com.example.ecommerce.inventory_service.entity.Product;
import com.example.ecommerce.inventory_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<ProductDto> getAllInventory() {

        return productRepository.findAll().stream().map(product -> modelMapper.map(product,ProductDto.class)).toList();

    }

    public ProductDto getProductById(Long id) {
        return modelMapper.map(productRepository.findById(id),ProductDto.class);
    }

    @Transactional
    public Double reduceStocks(OrderRequestDto orderRequestDto) {

        log.info("reducting-dtocks");
        Double totalPrice = 0.0;
        for(OrderRequestItemDto orderRequestItemDto : orderRequestDto.getItems()){

            Long productId = orderRequestItemDto.getProductId();
            Integer quantity  = orderRequestItemDto.getQuantity();

            Product product = productRepository.findById(productId).orElseThrow(()->new RuntimeException("Product not found with is "+productId));
            if(product.getStock()<quantity)
                throw new RuntimeException("Product cannot be fullfilled for given Quantity");

            product.setStock(product.getStock()-quantity);
            productRepository.save(product);
            totalPrice += product.getPrice()*quantity;
        }

        return totalPrice;
    }
}
