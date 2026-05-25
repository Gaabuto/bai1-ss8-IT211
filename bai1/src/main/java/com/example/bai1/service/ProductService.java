package com.example.bai1.service;

import com.example.bai1.model.entity.Product;
import com.example.bai1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public String stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Khong tim thay san pham");
        }

        return "Nhap kho thanh cong";
    }

    public String stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException(
                    "Khong du so luong ton kho hoac khong ton tai SKU"
            );
        }

        return "Xuat kho thanh cong";
    }

    public String deleteProduct(
            Long id,
            String username,
            String role
    ) {

        productRepository.deleteById(id);

        return "Xoa san pham thanh cong";
    }

    public String inspectInventory(
            String username,
            String role
    ) {

        List<Product> products = productRepository.findAll();

        int totalQuantity = 0;
        double totalValue = 0;

        for (Product p : products) {

            totalQuantity += p.getQuantity();

            totalValue +=
                    p.getQuantity() * p.getPrice();
        }

        return "Tong so luong: "
                + totalQuantity
                + " | Tong gia tri: "
                + totalValue;
    }
}