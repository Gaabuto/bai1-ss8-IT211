package com.example.bai1.aspect;

import com.example.bai1.model.entity.InventoryLog;
import com.example.bai1.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository logRepository;

    @AfterReturning("""
        execution(* com.example.demo.service.ProductService.stockIn(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = new InventoryLog();

        log.setTimestamp(LocalDateTime.now());

        log.setUsername(username);

        log.setAction("STOCK_IN");

        log.setDetail(
                "User: "
                        + username
                        + " performed STOCK_IN successfully. Quantity changed: "
                        + quantity
        );

        logRepository.save(log);
    }

    @AfterReturning("""
        execution(* com.example.bai1.service.ProductService.stockOut(..))
        && args(sku, quantity, username, role)
    """)
    public void logStockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    ) {

        InventoryLog log = new InventoryLog();

        log.setTimestamp(LocalDateTime.now());

        log.setUsername(username);

        log.setAction("STOCK_OUT");

        log.setDetail(
                "User: "
                        + username
                        + " performed STOCK_OUT successfully. Quantity changed: "
                        + quantity
        );

        logRepository.save(log);
    }
}