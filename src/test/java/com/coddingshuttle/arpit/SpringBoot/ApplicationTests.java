package com.coddingshuttle.arpit.SpringBoot;

import com.coddingshuttle.arpit.SpringBoot.entities.Product;
import com.coddingshuttle.arpit.SpringBoot.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@SpringBootTest
class ApplicationTests {

	@Autowired
	ProductRepository productRepository;
	@Test
	void contextLoads() {
	}

	@Test
	void testRepository(){
		for (int i = 1; i <= 20; i++) {
			Product product = Product.builder()
					.sku("SKU-" + i)
					.title("Product-" + i)
					.price(BigDecimal.valueOf(10 + i))
					.quantity(5 + i)
					.build();

			productRepository.save(product);
		}


	}

//	@Test
//	void customQuery(){
//
//
//		List<Product> product1=productRepository.findByQuantityAndPrice(12,BigDecimal.valueOf(20));
////		List<Product> product=productRepository.findByTitle("Nestl Chocoloate");
//		Optional<Product> p2=productRepository.findByTitleAndPrice("Pepsi",BigDecimal.valueOf(20));
//
//		p2.ifPresent(p->System.out.println(p));
//		System.out.println(product1);
//	}
}
