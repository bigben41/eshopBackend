package com.eshop.projectbackend.api;

import com.eshop.projectbackend.config.EnvConfig;
import com.eshop.projectbackend.data.cartItem.domainObject.CartItemDetailData;
import com.eshop.projectbackend.data.cartItem.dto.response.CartItemResponseDto;
import com.eshop.projectbackend.data.cartItem.dto.response.SuccessResponseDto;
import com.eshop.projectbackend.service.CartItemService;
import com.eshop.projectbackend.util.JwtUtil;
import org.springframework.security.core.parameters.P;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/cart")
@CrossOrigin({EnvConfig.devEnvBaseUrl, EnvConfig.prodEnvBaseUrl})

public class CartItemApi {
    private CartItemService cartItemService;

    public CartItemApi(CartItemService cartItemService) {
        this.cartItemService = cartItemService;
    }

    @PutMapping("/{pid}/{quantity}")
    public SuccessResponseDto putCartItem(JwtAuthenticationToken jwt,
                            @PathVariable int pid,
                            @PathVariable int quantity){
        cartItemService.putCartItem(pid, quantity, JwtUtil.getFirebaseUser(jwt));
        return new SuccessResponseDto();
    }

    @GetMapping()
    public List<CartItemResponseDto> getAllCartItem(JwtAuthenticationToken jwt){
        List<CartItemResponseDto> cartItemResponseDtoList = new ArrayList<>();
        for (CartItemDetailData cartItemDetailData :
                cartItemService.getAllCartItemByFirebaseUserData(JwtUtil.getFirebaseUser(jwt))){
            cartItemResponseDtoList.add(new CartItemResponseDto(cartItemDetailData));
        }
        return cartItemResponseDtoList;

    }

    @PatchMapping("/{pid}/{quantity}")
    public CartItemResponseDto patchCartItemQuantity(JwtAuthenticationToken jwt,
                                                    @PathVariable int pid,
                                                    @PathVariable int quantity){
        return new CartItemResponseDto(
                cartItemService.patchCartItemQuantity(pid, quantity,
                        JwtUtil.getFirebaseUser(jwt))
        );
    }

    @DeleteMapping("/{pid}")
    public SuccessResponseDto deleteCartItem(JwtAuthenticationToken jwt,
                                             @PathVariable int pid){
        cartItemService.deleteCartItem(JwtUtil.getFirebaseUser(jwt), pid);
        return new SuccessResponseDto();
    }
}
