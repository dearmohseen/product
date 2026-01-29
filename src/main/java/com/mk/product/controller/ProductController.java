package com.mk.product.controller;

import com.mk.product.bean.ProductBean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    public List<ProductBean> getProducts() {
        List<ProductBean> products = new ArrayList<>();
        ProductBean product = new ProductBean();
        return products;
    }
}
