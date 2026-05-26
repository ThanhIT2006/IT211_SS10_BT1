package re.bt1.service;

import re.bt1.dto.AddCartRequest;
import re.bt1.entity.CartItem;
import re.bt1.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartRepository cartRepository;

    public CartItem addToCart(AddCartRequest request) {

        log.info(
                "Nhận request thêm sản phẩm vào giỏ: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        if (request.getQuantity() <= 0) {

            log.warn(
                    "Phát hiện quantity không hợp lệ: userId={}, productId={}, quantity={}",
                    request.getUserId(),
                    request.getProductId(),
                    request.getQuantity()
            );

            throw new IllegalArgumentException("Quantity phải lớn hơn 0");
        }

        CartItem existingItem = cartRepository.findByUserIdAndProductId(
                request.getUserId(),
                request.getProductId()
        );

        if (existingItem != null) {

            existingItem.setQuantity(
                    existingItem.getQuantity() + request.getQuantity()
            );

            log.info(
                    "Cộng dồn sản phẩm thành công: productId={}, quantity mới={}",
                    existingItem.getProductId(),
                    existingItem.getQuantity()
            );

            return existingItem;
        }

        CartItem newItem = new CartItem(
                null,
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        cartRepository.save(newItem);

        log.info(
                "Thêm sản phẩm mới vào giỏ thành công: {}",
                newItem
        );

        return newItem;
    }

    public List<CartItem> getCartByUser(String userId) {

        log.info("Lấy giỏ hàng của userId={}", userId);

        return cartRepository.findByUserId(userId);
    }
}