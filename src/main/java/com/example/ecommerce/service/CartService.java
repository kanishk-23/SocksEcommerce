package com.example.ecommerce.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.CartItemRepository;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.UserRepository;


public class CartService{
   
    @Autowired
    private ProductRepository productRepo;
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private CartItemRepository cartitemRepo;

    @Autowired
    private CartRepository cartRepo;


    public String addtocart(Long UserId, Long ProductId, int quantity){
        Optional<user> user = userRepo.findById(UserId);
        Optional<user> Product = productRepo.findById(ProductId);

        if (user.isEmpty() || product.isEmpty()) {
            return "User or Product not found!";
        }

        Cart cart = cartRepo.findByUser(user.get())
                        .orElseGet(() -> {
                            Cart newCart = new Cart();
                            newCart.setUser(user.get());
                            return cartRepo.save(newCart);
                        });

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product.get());
        item.setQty(quantity);
        cartItemRepo.save(item);

        // Update total price
        BigDecimal total = cart.getCartItems().stream()
            .map(ci -> ci.getProduct().getPrice().multiply(BigDecimal.valueOf(ci.getQty())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        cart.setTotalPrice(total);
        cartRepo.save(cart);

        return "Product added to cart successfully!";
    }

    // View cart
    public Optional<Cart> getCart(Long userId) {
        Optional<User> user = userRepo.findById(userId);
        return user.flatMap(cartRepo::findByUser);
    }

    // Empty cart
    public String emptyCart(Long userId) {
        Optional<User> user = userRepo.findById(userId);
        if (user.isPresent()) {
            cartRepo.findByUser(user.get()).ifPresent(cartRepo::delete);
            return "Cart emptied successfully!";
        }
        return "User not found!";
    }
    }
}