package com.eshop.projectbackend.repository;

import com.eshop.projectbackend.data.cartItem.entity.CartItemEntity;
import com.eshop.projectbackend.data.user.entity.UserEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends CrudRepository<CartItemEntity, Integer> {

    Optional<CartItemEntity> findByUser_UidAndProduct_Pid(Integer uid, Integer pid);

    List<CartItemEntity> findAllByUser (UserEntity user);

    int deleteAllByUser(UserEntity user);

    boolean existsByUser(UserEntity userEntity);
}
