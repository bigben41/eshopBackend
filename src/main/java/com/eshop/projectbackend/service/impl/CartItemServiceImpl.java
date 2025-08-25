package com.eshop.projectbackend.service.impl;

import com.eshop.projectbackend.data.cartItem.domainObject.CartItemDetailData;
import com.eshop.projectbackend.data.cartItem.entity.CartItemEntity;
import com.eshop.projectbackend.data.product.entity.ProductEntity;
import com.eshop.projectbackend.data.user.domainobject.FirebaseUserData;
import com.eshop.projectbackend.data.user.entity.UserEntity;
import com.eshop.projectbackend.exception.CartItemNotFoundException;
import com.eshop.projectbackend.exception.NotEnoughStockToCartException;
import com.eshop.projectbackend.exception.ProductNotFoundException;
import com.eshop.projectbackend.exception.QuantityNotPositiveNumberException;
import com.eshop.projectbackend.repository.CartItemRepository;
import com.eshop.projectbackend.service.CartItemService;
import com.eshop.projectbackend.service.ProductService;
import com.eshop.projectbackend.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CartItemServiceImpl implements CartItemService {
    private Logger logger = LoggerFactory.getLogger(CartItemServiceImpl.class);
    private UserService userService;
    private CartItemRepository cartItemRepository;
    private ProductService productService;

    public CartItemServiceImpl(UserService userService, CartItemRepository cartItemRepository, ProductService productService) {
        this.userService = userService;
        this.cartItemRepository = cartItemRepository;
        this.productService = productService;
    }

    @Override
    public boolean putCartItem(int pid, int quantity, FirebaseUserData firebaseUserData){
        try {
            if (isValidQuantity(quantity)){
                throw new QuantityNotPositiveNumberException();
            }

            ProductEntity productEntity = productService.getEntityByPid(pid);
            if (!hasEnoughStock(productEntity, quantity)) {
                throw new NotEnoughStockToCartException();
            }

            UserEntity userEntity = getUserEntity(firebaseUserData);
            Optional<CartItemEntity> optionalCartItemEntity = cartItemRepository.findByUser_UidAndProduct_Pid(userEntity.getUid(), pid);

            if (optionalCartItemEntity.isPresent()) {
                CartItemEntity cartItemEntity = optionalCartItemEntity.get();
                if (!hasEnoughStock(productEntity, cartItemEntity.getQuantity() + quantity)) {
                    throw new NotEnoughStockToCartException();
                }
                cartItemEntity.setQuantity(cartItemEntity.getQuantity() + quantity);
                cartItemRepository.save(cartItemEntity);

            } else {
                CartItemEntity cartItemEntity = new CartItemEntity(userEntity, productEntity, quantity);
                cartItemRepository.save(cartItemEntity);
            }
            return true;
        } catch (QuantityNotPositiveNumberException ex){
            logger.warn("Put: Quantity is Not Positive Number!");
            throw ex;
        } catch (ProductNotFoundException ex){
            logger.warn("Put: Product with pid " + pid + " is Not Found!");
            throw ex;
        } catch (NotEnoughStockToCartException ex) {
            logger.warn("Put: The Product with pid " + pid + " has Not Enough Stock");
            throw ex;
        }
    }

    @Override
    public List<CartItemDetailData> getAllCartItemByFirebaseUserData(FirebaseUserData data){
        return getDataListByUser(getUserEntity(data));
    }

    @Override
    public CartItemDetailData patchCartItemQuantity(int pid, int quantity, FirebaseUserData firebaseUserData){
        try {
            if (isValidQuantity(quantity)){
                throw new QuantityNotPositiveNumberException();
            }

            UserEntity userEntity = getUserEntity(firebaseUserData);
            CartItemEntity cartItemEntity = getEntityByUidAndPid(userEntity.getUid(), pid);

            ProductEntity productEntity = productService.getEntityByPid(pid);
            if (!hasEnoughStock(productEntity, quantity)) {
                throw new NotEnoughStockToCartException();
            }

            cartItemEntity.setQuantity(quantity);
            return new CartItemDetailData(cartItemRepository.save(cartItemEntity));
        } catch (QuantityNotPositiveNumberException ex){
            logger.warn("Patch: Quantity is Not Positive Number!");
            throw ex;
        } catch (CartItemNotFoundException ex) {
            logger.warn("Patch: Product with pid " + pid + " is Not Found in Cart!");
            throw ex;
        } catch (ProductNotFoundException ex){
            logger.warn("Patch: Product with pid " + pid + " is Not Found!");
            throw ex;
        } catch (NotEnoughStockToCartException ex) {
            logger.warn("Patch: The Product with pid " + pid + " has Not Enough Stock");
            throw ex;
        }
    }

    @Transactional
    @Override
    public boolean deleteCartItem(FirebaseUserData firebaseUserData, Integer pid){
        try {
        UserEntity userEntity = getUserEntity(firebaseUserData);
        cartItemRepository.delete(getEntityByUidAndPid(userEntity.getUid(),pid));
        return true;
        } catch (CartItemNotFoundException ex) {
            logger.warn("Delete: Product with pid " + pid + " is Not Found in Cart!");
            throw ex;
        }
    }

    public UserEntity getUserEntity(FirebaseUserData data){
        return userService.getEntityByFirebaseUserData(data);
    }

    public CartItemEntity getEntityByUidAndPid (Integer uid, Integer pid) {
        return cartItemRepository.findByUser_UidAndProduct_Pid(uid, pid).
                orElseThrow(CartItemNotFoundException::new);
    }

    @Override
    public List<CartItemEntity> getAllEntityByUser(UserEntity user){
        return cartItemRepository.findAllByUser(user);
    }


    @Transactional
    @Override
    public void emptyUserCart (UserEntity userEntity){
        cartItemRepository.deleteAllByUser(userEntity);
    }

    public List<CartItemDetailData> getDataListByUser(UserEntity user){
        List<CartItemDetailData> cartItemDetailDataList = new ArrayList<>();
        for (CartItemEntity cartItemEntity : getAllEntityByUser(user)){
            cartItemDetailDataList.add(new CartItemDetailData(cartItemEntity));
        }
        return cartItemDetailDataList;
    }

    public boolean hasEnoughStock(ProductEntity productEntity, Integer quantity){
        return productEntity.getStock() >= quantity;
    }

    public boolean isValidQuantity (Integer quantity) {
        return quantity <= 0;
    }

    @Override
    public boolean checkCartEmpty (UserEntity userEntity){
        return cartItemRepository.existsByUser(userEntity);
    }
}
