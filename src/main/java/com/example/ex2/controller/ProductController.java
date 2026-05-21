package com.example.ex2.controller;

import com.example.ex2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping("/add")
    public String addProduct() {
        productService.addProduct("Laptop");
        return "Thêm sản phẩm thành công";
    }

    @GetMapping
    public String getProduct() {
        productService.getProduct();
        return "Lấy sản phẩm thành công";
    }
}