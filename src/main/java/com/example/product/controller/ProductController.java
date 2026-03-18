package com.example.product.controller;

import com.example.product.entity.Product;
import com.example.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // ✅ 1. Get by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repository.findByCategory(category);
    }

    // ✅ 2. Filter by price range
    @GetMapping("/filter")
    public List<Product> filterByPrice(
            @RequestParam double min,
            @RequestParam double max) {
        return repository.findByPriceBetween(min, max);
    }

    // ✅ 3. Sorted products
    @GetMapping("/sorted")
    public List<Product> getSortedProducts() {
        return repository.getProductsSortedByPrice();
    }

    // ✅ 4. Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensive(@PathVariable double price) {
        return repository.getExpensiveProducts(price);
    }
}