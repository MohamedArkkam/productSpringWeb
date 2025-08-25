package com.product.productSpringWeb;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

        @Autowired
        ProductDB productDB;

        public List<ProductM> getAllProducts() {
        return productDB.findAll();
    }

        public ProductM getProductByName(String name) {
            return productDB.findByName(name);
        }

        public ProductM getProductById(Integer id) {
            return productDB.findById(id).orElse(null);
        }

        public ProductM createProduct(ProductM product) {
            return productDB.save(product);
        }
}
