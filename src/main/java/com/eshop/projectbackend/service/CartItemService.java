package com.eshop.projectbackend.service;

import com.eshop.projectbackend.data.cartItem.domainObject.CartItemDetailData;
import com.eshop.projectbackend.data.cartItem.entity.CartItemEntity;
import com.eshop.projectbackend.data.user.domainobject.FirebaseUserData;
import com.eshop.projectbackend.data.user.entity.UserEntity;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CartItemService {
    boolean putCartItem(int pid, int quantity, FirebaseUserData firebaseUserData);

    List<CartItemDetailData> getAllCartItemByFirebaseUserData(FirebaseUserData data);

    CartItemDetailData patchCartItemQuantity(int pid, int quantity, FirebaseUserData firebaseUserData);

    @Transactional
    boolean deleteCartItem(FirebaseUserData firebaseUserData, Integer pid);

    List<CartItemEntity> getAllEntityByUser(UserEntity user);

    @Transactional
    void emptyUserCart(UserEntity userEntity);

    boolean checkCartEmpty(UserEntity userEntity);
}
