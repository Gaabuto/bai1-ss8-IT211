package com.example.bai1.controller;

import com.example.bai1.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public String stockIn(

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role,

            @Valid
            @RequestBody
            StockRequestDTO request
    ) {

        return productService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );
    }

    @PostMapping("/stock-out")
    public String stockOut(

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role,

            @Valid
            @RequestBody
            StockRequestDTO request
    ) {

        return productService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );
    }

    @GetMapping("/inspect")
    public String inspect(

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role
    ) {

        return productService.inspectInventory(
                username,
                role
        );
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(

            @PathVariable
            Long id,

            @RequestHeader("X-User")
            String username,

            @RequestHeader("X-Role")
            String role
    ) {

        return productService.deleteProduct(
                id,
                username,
                role
        );
    }
}
