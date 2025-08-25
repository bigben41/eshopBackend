package com.eshop.projectbackend.data.transaction.dto;

import com.eshop.projectbackend.data.transaction.domainobject.TransactionDetailData;
import com.eshop.projectbackend.data.transaction.status.TransactionStatus;
import com.eshop.projectbackend.data.transactionProuduct.domainobject.TransactionProductDetailData;
import com.eshop.projectbackend.data.transactionProuduct.dto.TransactionProductResponseDto;
import com.eshop.projectbackend.data.user.domainobject.UserDetailData;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionResponseDto {
    private Integer tid;
    @JsonProperty("buyer_uid")
    private Integer buyerUid;
    @JsonFormat(pattern = "yyyyMMdd'T'HH:mm:ss")
    private LocalDateTime dateTime;
    private TransactionStatus status;
    private BigDecimal total;
    @JsonProperty("items")
    private List<TransactionProductResponseDto> transactionProductResponseDtoList = new ArrayList<>();

    public TransactionResponseDto(TransactionDetailData data) {
        this.tid = data.getTid();
        this.buyerUid = data.getBuyer().getUid();
        this.dateTime = data.getDateTime();
        this.status = data.getStatus();
        this.total = data.getTotal();
        setTransactionProductResponseDtoList(data);
    }

    public Integer getTid() {
        return tid;
    }

    public void setTid(Integer tid) {
        this.tid = tid;
    }

    public Integer getBuyerUid() {
        return buyerUid;
    }

    public void setBuyerUid(Integer buyerUid) {
        this.buyerUid = buyerUid;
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

    public List<TransactionProductResponseDto> getTransactionProductResponseDtoList() {
        return transactionProductResponseDtoList;
    }

    public void setTransactionProductResponseDtoList(List<TransactionProductResponseDto> transactionProductResponseDtoList) {
        this.transactionProductResponseDtoList = transactionProductResponseDtoList;
    }

    public void setTransactionProductResponseDtoList(TransactionDetailData data) {
        for(TransactionProductDetailData transactionProductDetailData : data.getTransactionProductDetailDataList()){
            this.transactionProductResponseDtoList.add(new TransactionProductResponseDto(transactionProductDetailData));
        }
    }
}
