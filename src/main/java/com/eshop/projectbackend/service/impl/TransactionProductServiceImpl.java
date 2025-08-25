package com.eshop.projectbackend.service.impl;

import com.eshop.projectbackend.data.cartItem.entity.CartItemEntity;
import com.eshop.projectbackend.data.transaction.entity.TransactionEntity;
import com.eshop.projectbackend.data.transactionProuduct.entity.TransactionProductEntity;
import com.eshop.projectbackend.exception.CartIsEmptyException;
import com.eshop.projectbackend.repository.TransactionProductRepository;
import com.eshop.projectbackend.service.CartItemService;
import com.eshop.projectbackend.service.TransactionProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TransactionProductServiceImpl implements TransactionProductService {
    private CartItemService cartItemService;
    private TransactionProductRepository transactionProductRepository;

    public TransactionProductServiceImpl(CartItemService cartItemService, TransactionProductRepository transactionProductRepository) {
        this.cartItemService = cartItemService;
        this.transactionProductRepository = transactionProductRepository;
    }

    @Override
    public List<TransactionProductEntity> createTransactionProductList(TransactionEntity transactionEntity){
        List<CartItemEntity> cartItemEntityList = cartItemService.getAllEntityByUser(transactionEntity.getBuyer());

        List<TransactionProductEntity> transactionProductEntityList = new ArrayList<>();

        for (CartItemEntity cartItemEntity : cartItemEntityList){
            transactionProductEntityList.add(
                    transactionProductRepository.save(
                            new TransactionProductEntity(transactionEntity, cartItemEntity)));
        }

        return transactionProductEntityList;
    }
}
