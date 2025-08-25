package com.product.productSpringWeb;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDB extends JpaRepository<ProductM, Integer> {

    ProductM findByName(String name);

    
}
