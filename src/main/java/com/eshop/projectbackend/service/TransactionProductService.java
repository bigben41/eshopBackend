package com.eshop.projectbackend.service;

import com.eshop.projectbackend.data.transaction.entity.TransactionEntity;
import com.eshop.projectbackend.data.transactionProuduct.entity.TransactionProductEntity;
import org.springframework.stereotype.Service;

import java.util.List;


public interface TransactionProductService {

    List<TransactionProductEntity> createTransactionProductList(TransactionEntity transactionEntity);
}
