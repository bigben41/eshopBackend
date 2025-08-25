package com.eshop.projectbackend.service;

import com.eshop.projectbackend.data.transaction.domainobject.TransactionDetailData;
import com.eshop.projectbackend.data.user.domainobject.FirebaseUserData;

public interface TransactionService {
    TransactionDetailData prepareTransaction (FirebaseUserData firebaseUserData);

    TransactionDetailData getTransactionByTid(FirebaseUserData firebaseUserData, Integer tid);

    boolean transactionProcessing(FirebaseUserData firebaseUserData, Integer tid);

    TransactionDetailData finishTransaction(FirebaseUserData firebaseUserData, Integer tid);
}
