package com.eshop.projectbackend.api;

import com.eshop.projectbackend.config.EnvConfig;
import com.eshop.projectbackend.data.cartItem.dto.response.SuccessResponseDto;
import com.eshop.projectbackend.data.transaction.dto.TransactionResponseDto;
import com.eshop.projectbackend.service.TransactionService;
import com.eshop.projectbackend.util.JwtUtil;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
@CrossOrigin({EnvConfig.devEnvBaseUrl, EnvConfig.prodEnvBaseUrl})

public class TransactionApi {
    private TransactionService transactionService;

    public TransactionApi(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/prepare")
    public TransactionResponseDto prepareTransaction (JwtAuthenticationToken jwt){
        return new TransactionResponseDto(
                transactionService.prepareTransaction(JwtUtil.getFirebaseUser(jwt))
        );
    }

    @GetMapping("/{tid}")
    public TransactionResponseDto getTransactionByTid (JwtAuthenticationToken jwt,
                                                       @PathVariable Integer tid){
        return new TransactionResponseDto(
                transactionService.getTransactionByTid(JwtUtil.getFirebaseUser(jwt), tid)
        );
    }

    @PatchMapping("/{tid}/pay")
    public SuccessResponseDto transactionProcessing (JwtAuthenticationToken jwt,
                                                     @PathVariable Integer tid){
        transactionService.transactionProcessing(JwtUtil.getFirebaseUser(jwt), tid);
        return new SuccessResponseDto();
    }

    @PatchMapping("{tid}/finish")
    public TransactionResponseDto finishTransaction (JwtAuthenticationToken jwt,
                                                     @PathVariable Integer tid){
        return new TransactionResponseDto(
                transactionService.finishTransaction(JwtUtil.getFirebaseUser(jwt), tid)
        );
    }
}
