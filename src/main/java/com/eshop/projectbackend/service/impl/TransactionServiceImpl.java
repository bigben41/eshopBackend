package com.eshop.projectbackend.service.impl;

import com.eshop.projectbackend.data.transaction.domainobject.TransactionDetailData;
import com.eshop.projectbackend.data.transaction.entity.TransactionEntity;
import com.eshop.projectbackend.data.transaction.status.TransactionStatus;
import com.eshop.projectbackend.data.transactionProuduct.entity.TransactionProductEntity;
import com.eshop.projectbackend.data.user.domainobject.FirebaseUserData;
import com.eshop.projectbackend.data.user.entity.UserEntity;
import com.eshop.projectbackend.exception.CartIsEmptyException;
import com.eshop.projectbackend.exception.TransactionNotFoundException;
import com.eshop.projectbackend.exception.InvalidTransactionStatusException;
import com.eshop.projectbackend.repository.TransactionRepository;
import com.eshop.projectbackend.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {
    private Logger logger = LoggerFactory.getLogger(TransactionServiceImpl.class);
    private UserService userService;
    private TransactionProductService transactionProductService;
    private TransactionRepository transactionRepository;
    private ProductService productService;
    private CartItemService cartItemService;

    public TransactionServiceImpl(UserService userService, TransactionProductService transactionProductService, TransactionRepository transactionRepository, ProductService productService, CartItemService cartItemService) {
        this.userService = userService;
        this.transactionProductService = transactionProductService;
        this.transactionRepository = transactionRepository;
        this.productService = productService;
        this.cartItemService = cartItemService;
    }

    @Override
    public TransactionDetailData prepareTransaction(FirebaseUserData firebaseUserData){
        try {
            UserEntity userEntity = getUserEntityByFirebaseUserData(firebaseUserData) ;

            if (!cartItemService.checkCartEmpty(userEntity)){
                throw new CartIsEmptyException();
            }

            TransactionEntity transactionEntity =
                    transactionRepository.save(new TransactionEntity(userEntity));

            List<TransactionProductEntity> transactionProductEntityList =
                    transactionProductService.createTransactionProductList(transactionEntity);

            transactionEntity.setTransactionProductEntityList(transactionProductEntityList);
            transactionEntity.setTotal(getTotal(transactionProductEntityList));
            transactionEntity = transactionRepository.save(transactionEntity);

            return new TransactionDetailData(transactionEntity);
        } catch (CartIsEmptyException ex){
            logger.warn("Prepare Transaction: Cart Is Empty!");
            throw ex;
        }
    }

    @Override
    public TransactionDetailData getTransactionByTid(FirebaseUserData firebaseUserData, Integer tid){
        try {
            return new TransactionDetailData(
                    getEntityByTidAndUid(tid, getUserEntityByFirebaseUserData(firebaseUserData).getUid())
            );
        } catch (TransactionNotFoundException ex){
            logger.warn("Get Transaction: Transaction with tid "+ tid + " is Not Found!");
            throw ex;
        }
    }

    @Override
    public boolean transactionProcessing(FirebaseUserData firebaseUserData, Integer tid){
        try {
            TransactionEntity transactionEntity = getEntityByTidAndUid(
                    tid, getUserEntityByFirebaseUserData(firebaseUserData).getUid()
            );
            if (transactionEntity.getStatus() != TransactionStatus.PREPARE) {
                throw new InvalidTransactionStatusException();
            }
            transactionEntity.setStatus(TransactionStatus.PROCESSING);
            transactionRepository.save(transactionEntity);

            return true;
        } catch (InvalidTransactionStatusException ex) {
            logger.warn("Transaction Processing: Transaction Status is not PREPARE");
            throw ex;
        } catch (TransactionNotFoundException ex){
            logger.warn("Transaction Processing: Transaction with tid "+ tid + " is Not Found!");
            throw ex;
        }
    }

    @Override
    public TransactionDetailData finishTransaction (FirebaseUserData firebaseUserData, Integer tid){
        try {
            UserEntity userEntity = getUserEntityByFirebaseUserData(firebaseUserData);

            TransactionEntity transactionEntity = getEntityByTidAndUid(
                    tid, userEntity.getUid()
            );

            if (transactionEntity.getStatus() != TransactionStatus.PROCESSING) {
                throw new InvalidTransactionStatusException();
            }

            for (TransactionProductEntity transactionProductEntity : transactionEntity.getTransactionProductEntityList()) {
                productService.deductStock(transactionProductEntity.getPid(), transactionProductEntity.getQuantity());
            }

            cartItemService.emptyUserCart(userEntity);
            transactionEntity.setStatus(TransactionStatus.SUCCESS);
            return new TransactionDetailData(transactionRepository.save(transactionEntity));
        } catch (InvalidTransactionStatusException ex){
            logger.warn("Transaction Processing: Transaction Status is not PROCESSING");
            throw ex;
        } catch (TransactionNotFoundException ex){
            logger.warn("Finish Transaction: Transaction with tid "+ tid + " is Not Found!");
            throw ex;
        }

    }

    public UserEntity getUserEntityByFirebaseUserData(FirebaseUserData firebaseUserData){
        return userService.getEntityByFirebaseUserData(firebaseUserData);
    }

    public BigDecimal getTotal(List<TransactionProductEntity> transactionProductEntityList){
        BigDecimal total = BigDecimal.ZERO;
        for(TransactionProductEntity transactionProductEntity : transactionProductEntityList){
            BigDecimal price = transactionProductEntity.getPrice();
            Integer quantity = transactionProductEntity.getQuantity();
            total = total.add(price.multiply(BigDecimal.valueOf(quantity)));
        }
        return total;
    }


    public TransactionEntity getEntityByTidAndUid (Integer tid, Integer uid){
        return transactionRepository.findByTidAndBuyer_Uid(tid, uid).orElseThrow(TransactionNotFoundException::new);
    }
}
