package re.bt1.controller;

import re.bt1.dto.AddCartRequest;
import re.bt1.entity.CartItem;
import re.bt1.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public CartItem addToCart(
            @Valid @RequestBody AddCartRequest request,
            BindingResult bindingResult
    ) {

        if (bindingResult.hasErrors()) {

            log.warn(
                    "Request không hợp lệ: {}",
                    bindingResult.getFieldError().getDefaultMessage()
            );

            throw new IllegalArgumentException(
                    bindingResult.getFieldError().getDefaultMessage()
            );
        }

        return cartService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ) {

        log.info("Request lấy giỏ hàng userId={}", userId);

        return cartService.getCartByUser(userId);
    }
}
