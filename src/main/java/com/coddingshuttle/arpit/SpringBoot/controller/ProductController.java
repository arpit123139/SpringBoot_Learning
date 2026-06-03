package com.coddingshuttle.arpit.SpringBoot.controller;

import com.coddingshuttle.arpit.SpringBoot.dto.InventortStatDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.productDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.ProductEntity;
import com.coddingshuttle.arpit.SpringBoot.repositories.ProductRepository;
import com.coddingshuttle.arpit.SpringBoot.service.ProductService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductController {


    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping
    public List<productDTO> getAllProducts()
    {
      return productService.findAll();
    }

    @PutMapping(path = "/{id}/{price}")
    public int updatePriceById(@PathVariable String id, @PathVariable BigDecimal price)
    {
        Long id1=Long.parseLong(id);
        return productService.updatePriceById(id1,price);
    }

    @GetMapping("cost")
    public BigDecimal totalCostProductWise()
    {
        return productService.totalInventoryCost().getCost();
    }
}
