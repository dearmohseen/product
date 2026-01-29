package com.mk.product.service;

import com.mk.product.bean.ProductBean;
import com.mk.product.entity.Product;
import com.mk.product.mapper.ProductMapper;
import com.mk.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository productRepository;

    @Autowired
    ProductMapper productMapper;

    @Override
    public List<ProductBean> getProducts() {
        List<Product> products = productRepository.findAll();
//        products.forEach(product -> {
//            System.out.println(product);
//        });
        return productMapper.toBeans(products);
    }

    @Override
    public ProductBean getProductById(Long id) {
        return productMapper.toBean(productRepository.getOne(id));
    }
}
