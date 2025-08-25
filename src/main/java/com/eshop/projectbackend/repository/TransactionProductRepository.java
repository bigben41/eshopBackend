package com.eshop.projectbackend.repository;

import com.eshop.projectbackend.data.transactionProuduct.entity.TransactionProductEntity;
import org.springframework.data.repository.CrudRepository;

public interface TransactionProductRepository extends CrudRepository<TransactionProductEntity, Integer> {
}
