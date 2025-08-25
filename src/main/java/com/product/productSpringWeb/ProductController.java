package com.product.productSpringWeb;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<ProductM> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/products/{name}")
    public ProductM getProductByName(@PathVariable String name) {
        return productService.getProductByName(name);
    }

    @GetMapping("/product/{id}")
    public ProductM getProductById(@PathVariable Integer id) {
        return productService.getProductById(id);
    }
    
    @PostMapping("/create")
    public ProductM createProduct(@RequestBody ProductM product) {
        return productService.createProduct(product);
    }

}
