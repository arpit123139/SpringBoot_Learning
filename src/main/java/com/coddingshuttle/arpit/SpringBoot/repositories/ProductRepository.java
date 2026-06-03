package com.coddingshuttle.arpit.SpringBoot.repositories;

import com.coddingshuttle.arpit.SpringBoot.dto.InventortStatDTO;
import com.coddingshuttle.arpit.SpringBoot.dto.productDTO;
import com.coddingshuttle.arpit.SpringBoot.entities.ProductEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {

    @Query("select new com.coddingshuttle.arpit.SpringBoot.dto.productDTO (p.sku,p.title) "+"from ProductEntity p"   )
    public List<productDTO> findAllProduct();

    //Aggregated Query
    // Find the total Cosy in our Inventory
    @Query("""
        SELECT new com.coddingshuttle.arpit.SpringBoot.dto.InventortStatDTO(
            SUM(p.price * p.quantity)
        )
        FROM ProductEntity p
    """)
    public InventortStatDTO totalInventoryCost();

    @Transactional
    @Modifying
    @Query("""
            UPDATE ProductEntity p set p.price=:price where p.id=:id
            """)
    int updatePriceById(@Param("id") Long id, @Param("price")BigDecimal price);
}
