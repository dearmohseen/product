package com.mk.product.controller;

import com.mk.product.bean.ProductBean;
import com.mk.product.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    private final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @GetMapping
    public List<ProductBean> getProducts() {
        logger.info("getProducts");
        return productService.getProducts();
    }

    @GetMapping("/{id}")
    public ProductBean getProductById(@PathVariable Long id) {
        logger.info("getProductById for id {}", id);
        return productService.getProductById(id);
    }
}
