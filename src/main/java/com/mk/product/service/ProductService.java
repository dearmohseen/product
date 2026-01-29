package com.mk.product.service;

import com.mk.product.bean.ProductBean;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    public List<ProductBean> getProducts();

    public ProductBean getProductById(Long id);
}
