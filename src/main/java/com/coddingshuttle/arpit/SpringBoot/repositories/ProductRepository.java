package com.coddingshuttle.arpit.SpringBoot.repositories;

import com.coddingshuttle.arpit.SpringBoot.entities.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByTitle(String title, Pageable pageable);
    List<Product> findByTitleOrderByPrice(String title);
    
    List<Product> findByQuantityAndPrice(Integer qt, BigDecimal price);

    @Query("Select e from Product e where e.title=?1 and e.price=?2")  // JPQL
    Optional<Product> findByTitleAndPrice(String title, BigDecimal price);

    List<Product> findByOrderByPrice();
    List<Product> findBy(Sort sort);
}
