package com.eshop.projectbackend.data.cartItem.domainObject;

import com.eshop.projectbackend.data.cartItem.entity.CartItemEntity;
import com.eshop.projectbackend.data.product.domainObject.ProductDetailData;
import com.eshop.projectbackend.data.user.domainobject.UserDetailData;

public class CartItemDetailData {
    private Integer cid;
    private UserDetailData user;
    private ProductDetailData product;
    private Integer quantity;

    public CartItemDetailData(CartItemEntity entity) {
        this.cid = entity.getCid();
        this.user = new UserDetailData(entity.getUser());
        this.product = new ProductDetailData(entity.getProduct());
        this.quantity = entity.getQuantity();
    }

    public Integer getCid() {
        return cid;
    }

    public void setCid(Integer cid) {
        this.cid = cid;
    }

    public UserDetailData getUser() {
        return user;
    }

    public void setUser(UserDetailData user) {
        this.user = user;
    }

    public ProductDetailData getProduct() {
        return product;
    }

    public void setProduct(ProductDetailData product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
