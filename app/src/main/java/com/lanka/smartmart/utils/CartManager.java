package com.lanka.smartmart.utils;

import com.lanka.smartmart.models.CartItem;
import com.lanka.smartmart.models.Product;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private List<CartItem> cartItems;

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addToCart(Product product, int quantity) {
        // Check if product already exists in cart
        for (CartItem item : cartItems) {
            if (item.getProductId() == product.getId()) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        // Add new item
        cartItems.add(new CartItem(
                0,                      // cartId (use 0 for new items, database will assign real ID)
                product.getId(),        // productId
                product.getName(),      // productName
                product.getPrice(),     // price
                quantity,               // quantity
                product.getImage()      // image
        ));
    }

    public void removeFromCart(CartItem item) {
        cartItems.remove(item);
    }

    public void updateQuantity(CartItem item, int quantity) {
        if (quantity <= 0) {
            removeFromCart(item);
        } else {
            item.setQuantity(quantity);
        }
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public double getTotal() {
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getItemTotal();
        }
        return total;
    }

    public int getItemCount() {
        return cartItems.size();
    }

    public void clearCart() {
        cartItems.clear();
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }
}