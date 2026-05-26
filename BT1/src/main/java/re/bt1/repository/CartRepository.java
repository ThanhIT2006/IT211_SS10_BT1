package re.bt1.repository;

import re.bt1.entity.CartItem;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CartRepository {

    private final List<CartItem> cartItems = new ArrayList<>();

    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<CartItem> findAll() {
        return cartItems;
    }

    public List<CartItem> findByUserId(String userId) {
        return cartItems.stream()
                .filter(item -> item.getUserId().equals(userId))
                .toList();
    }

    public CartItem findByUserIdAndProductId(String userId, String productId) {
        return cartItems.stream()
                .filter(item ->
                        item.getUserId().equals(userId)
                                && item.getProductId().equals(productId))
                .findFirst()
                .orElse(null);
    }

    public CartItem save(CartItem cartItem) {

        if (cartItem.getId() == null) {
            cartItem.setId(idGenerator.getAndIncrement());
            cartItems.add(cartItem);
        }

        return cartItem;
    }

    public void delete(Long id) {
        cartItems.removeIf(item -> item.getId().equals(id));
    }
}
