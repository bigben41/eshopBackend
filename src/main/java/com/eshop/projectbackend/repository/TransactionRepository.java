package com.eshop.projectbackend.repository;

import com.eshop.projectbackend.data.transaction.entity.TransactionEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface TransactionRepository extends CrudRepository<TransactionEntity, Integer> {
    Optional<TransactionEntity> findByTidAndBuyer_Uid(Integer tid, Integer uid);
}
