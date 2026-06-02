package com.re.bai01.controller;

import com.re.bai01.dto.request.StockRequest;
import com.re.bai01.service.InventoryService;
import com.re.bai01.service.impl.InventoryServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.sql.results.internal.ResolvedSqlSelection;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final InventoryServiceImpl inventoryServiceImpl;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ){
        inventoryServiceImpl.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Nhập kho thành công");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ){
        inventoryServiceImpl.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Xuất kho thành công");
    }

    @GetMapping("/inspect")
    public ResponseEntity<String> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ){
        String report = inventoryServiceImpl.inspectInventory(username, role);
        return ResponseEntity.ok(report);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable("id") Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ){
        inventoryServiceImpl.deleteProduct(id, username, role);
        return ResponseEntity.ok("Xoá sản phẩm thành công");
    }
}
