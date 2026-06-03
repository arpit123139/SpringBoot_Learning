package com.coddingshuttle.arpit.SpringBoot.service;

import com.coddingshuttle.arpit.SpringBoot.dto.InventortStatDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.productDTO;
import com.coddingshuttle.arpit.SpringBoot.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<productDTO> findAll(){
        List<productDTO> res= productRepository.findAllProduct();
        for(productDTO p :res)
            System.out.println(p);

        return res;
    }

    public InventortStatDTO totalInventoryCost(){
        InventortStatDTO res= productRepository.totalInventoryCost();
        System.out.println(res);
        return res;
    }

    public int updatePriceById(Long id,BigDecimal price){
      int res= productRepository.updatePriceById(id,price);
        System.out.println(res);
        return res;
    }



}
