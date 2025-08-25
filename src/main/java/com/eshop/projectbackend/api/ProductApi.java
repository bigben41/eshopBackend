package com.eshop.projectbackend.api;

import com.eshop.projectbackend.config.EnvConfig;
import com.eshop.projectbackend.data.product.dto.response.GetAllProductResponseDto;
import com.eshop.projectbackend.data.product.domainObject.ProductDetailData;
import com.eshop.projectbackend.data.product.dto.response.ProductDetailResponseDto;
import com.eshop.projectbackend.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/public/product")
@CrossOrigin({EnvConfig.devEnvBaseUrl, EnvConfig.prodEnvBaseUrl})

public class ProductApi {
    private ProductService productService;

    public ProductApi(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<GetAllProductResponseDto> getAllProduct(){
        List<GetAllProductResponseDto> getAllProductResponseDtoList = new ArrayList<>();
        for (ProductDetailData productDetailData : productService.getALlProduct()){
            getAllProductResponseDtoList.add(new GetAllProductResponseDto(productDetailData));
        }
        return getAllProductResponseDtoList;
    }

    @GetMapping("/{id}")
    public ProductDetailResponseDto getProductByPid (@PathVariable(name = "id") Integer pid){
        return new ProductDetailResponseDto(productService.getProductByPid(pid));
    }
}
