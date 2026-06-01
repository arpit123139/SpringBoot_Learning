package com.coddingshuttle.arpit.SpringBoot.controller;

import com.coddingshuttle.arpit.SpringBoot.entities.Product;
import com.coddingshuttle.arpit.SpringBoot.repositories.ProductRepository;
import org.aspectj.lang.annotation.DeclareWarning;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductController {


    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Product> getAllProducts(@RequestParam(defaultValue = "id") String sortBy ,
                                        @RequestParam(defaultValue = "0") Integer page)
    {
        Pageable pageable= PageRequest.of(page,5,Sort.by(Sort.Direction.ASC,sortBy));

        //Not a Custom Method
        return productRepository.findAll(pageable).getContent();
    }
//    @GetMapping("/sort")
//    public List<Product> getAllProductsSorted(@RequestParam(defaultValue = "id") String sortBy)
//    {
////        return productRepository.findBy(Sort.by(Sort.Direction.DESC,sortBy));
//        return productRepository.findBy(Sort.by(Sort.Direction.DESC,sortBy,"quantity"));
//    }
}
