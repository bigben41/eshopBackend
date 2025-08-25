package com.eshop.projectbackend.service;

import com.eshop.projectbackend.data.product.domainObject.ProductDetailData;
import com.eshop.projectbackend.data.product.entity.ProductEntity;

import java.util.List;

public interface ProductService {
    List<ProductDetailData> getALlProduct();

    ProductDetailData getProductByPid(Integer pid);

    ProductEntity getEntityByPid(Integer pid);

    boolean deductStock(Integer pid, Integer quantity);
}
