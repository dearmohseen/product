package com.mk.product.mapper;

import com.mk.product.bean.ProductBean;
import com.mk.product.entity.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductBean toBean(Product product);

    // Collection mapping
    List<ProductBean> toBeans(List<Product> products);

}
