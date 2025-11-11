package com.example.ecommerce.repository;

import java.util.Optional;

import com.example.ecommerce.model.Cart;
import com.example.ecommerce.model.User;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
