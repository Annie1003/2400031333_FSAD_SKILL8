package com.klef.exp8_jpql;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")

public class ProductController {

    @Autowired
    private ProductRepository repo;

    // ADD PRODUCT
    @PostMapping
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }

    // GET ALL
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    // CATEGORY
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category) {
        return repo.findByCategory(category);
    }

    // PRICE RANGE
    @GetMapping("/filter")
    public List<Product> filter(@RequestParam double min,@RequestParam double max) {
        return repo.findByPriceBetween(min,max);
    }

    // SORT
    @GetMapping("/sorted")
    public List<Product> sort() {
        return repo.sortByPrice();
    }

    // EXPENSIVE
    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price) {
        return repo.expensiveProducts(price);
    }
}