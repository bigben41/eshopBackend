package com.eshop.projectbackend.data.transaction.domainobject;

import com.eshop.projectbackend.data.transaction.entity.TransactionEntity;
import com.eshop.projectbackend.data.transaction.status.TransactionStatus;
import com.eshop.projectbackend.data.transactionProuduct.domainobject.TransactionProductDetailData;
import com.eshop.projectbackend.data.transactionProuduct.entity.TransactionProductEntity;
import com.eshop.projectbackend.data.user.domainobject.UserDetailData;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionDetailData {
    private Integer tid;
    private UserDetailData buyer;
    private LocalDateTime dateTime;
    private TransactionStatus status;
    private BigDecimal total;
    private List<TransactionProductDetailData> transactionProductDetailDataList = new ArrayList<>();

    public TransactionDetailData(TransactionEntity entity) {
        this.tid = entity.getTid();
        this.buyer = new UserDetailData(entity.getBuyer());
        this.dateTime = entity.getDateTime();
        this.status = entity.getStatus();
        this.total = entity.getTotal();
        setTransactionProductDetailDataList(entity);
    }

    public Integer getTid() {
        return tid;
    }

    public void setTid(Integer tid) {
        this.tid = tid;
    }

    public UserDetailData getBuyer() {
        return buyer;
    }

    public void setBuyer(UserDetailData buyer) {
        this.buyer = buyer;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public List<TransactionProductDetailData> getTransactionProductDetailDataList() {
        return transactionProductDetailDataList;
    }

    public void setTransactionProductDetailDataList(List<TransactionProductDetailData> transactionProductDetailDataList) {
        this.transactionProductDetailDataList = transactionProductDetailDataList;
    }

    public void setTransactionProductDetailDataList(TransactionEntity entity){
        for (TransactionProductEntity transactionProductEntity: entity.getTransactionProductEntityList()){
            this.transactionProductDetailDataList.add(new TransactionProductDetailData(transactionProductEntity));
        }
    }
}
