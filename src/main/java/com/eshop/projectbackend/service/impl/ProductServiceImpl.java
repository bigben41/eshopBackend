package com.eshop.projectbackend.service.impl;

import com.eshop.projectbackend.data.product.domainObject.ProductDetailData;
import com.eshop.projectbackend.data.product.entity.ProductEntity;
import com.eshop.projectbackend.exception.NotEnoughStockWhilePayingException;
import com.eshop.projectbackend.exception.ProductNotFoundException;
import com.eshop.projectbackend.repository.ProductRepository;
import com.eshop.projectbackend.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private Logger logger = LoggerFactory.getLogger(ProductServiceImpl.class);
    private ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<ProductDetailData> getALlProduct(){
        List<ProductDetailData> productDetailDataList = new ArrayList<>();
        for (ProductEntity productEntity : productRepository.findAll()){
            productDetailDataList.add(new ProductDetailData(productEntity));
        }
        return productDetailDataList;
    }

    @Override
    public ProductDetailData getProductByPid (Integer pid) {
        try {
            return new ProductDetailData(getEntityByPid(pid));
        } catch (ProductNotFoundException ex){
            logger.warn("Product with pid " + pid + " is Not Found!");
            throw ex;
        }
    }


    @Override
    public ProductEntity getEntityByPid(Integer pid) {
        return productRepository.findById(pid).orElseThrow(ProductNotFoundException::new);
    }

    @Override
    public boolean deductStock(Integer pid, Integer quantity){
        ProductEntity productEntity = getEntityByPid(pid);

        if(productEntity.getStock() - quantity < 0 ){
            throw new NotEnoughStockWhilePayingException();
        }

        productEntity.setStock(productEntity.getStock() - quantity);
        productRepository.save(productEntity);

        return true;
    }
}
