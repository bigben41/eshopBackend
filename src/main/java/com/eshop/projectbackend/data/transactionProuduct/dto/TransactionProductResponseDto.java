package com.eshop.projectbackend.data.transactionProuduct.dto;

import com.eshop.projectbackend.data.product.dto.response.ProductDetailResponseDto;
import com.eshop.projectbackend.data.transactionProuduct.domainobject.TransactionProductDetailData;

import java.math.BigDecimal;

public class TransactionProductResponseDto {
    private Integer tpid;
    private ProductDetailResponseDto product;
    private Integer quantity;
    private BigDecimal subtotal;

    public TransactionProductResponseDto(TransactionProductDetailData data) {
        this.tpid = data.getTpid();
        this.product = new ProductDetailResponseDto(data);
        this.quantity = data.getQuantity();
        setSubtotal();
    }

    public Integer getTpid() {
        return tpid;
    }

    public void setTpid(Integer tpid) {
        this.tpid = tpid;
    }

    public ProductDetailResponseDto getProduct() {
        return product;
    }

    public void setProduct(ProductDetailResponseDto product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public void setSubtotal(){
        this.subtotal = this.product.getPrice().multiply(BigDecimal.valueOf(this.quantity));
    }
}
