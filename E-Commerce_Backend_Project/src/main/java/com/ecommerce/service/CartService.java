package com.ecommerce.service;

import com.ecommerce.entity.CartItem;
import com.ecommerce.repository.CartRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {

    private final CartRepository repo;

    public CartService(CartRepository repo) {
        this.repo = repo;
    }

    public CartItem add(CartItem item) {
        return repo.save(item);
    }

    public List<CartItem> getAll() {
        return repo.findAll();
    }
}