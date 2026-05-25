package com.example.b3.controller;

import com.example.b3.dto.InventoryRequest;
import com.example.b3.dto.KeeperRequest;
import com.example.b3.dto.ProductRequest;
import com.example.b3.entity.Product;
import com.example.b3.entity.WarehouseKeeper;
import com.example.b3.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody ProductRequest request) {
        return ResponseEntity.ok(inventoryService.createProduct(request));
    }

    @PostMapping("/keepers")
    public ResponseEntity<WarehouseKeeper> createKeeper(@RequestBody KeeperRequest request) {
        return ResponseEntity.ok(inventoryService.createKeeper(request));
    }

    @PostMapping("/inventory/import")
    public ResponseEntity<String> importInventory(@RequestBody InventoryRequest request) {
        try {
            inventoryService.importProduct(request);
            return ResponseEntity.ok("Nhập kho thành công");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/inventory/export")
    public ResponseEntity<String> exportInventory(@RequestBody InventoryRequest request) {
        try {
            inventoryService.exportProduct(request);
            return ResponseEntity.ok("Xuất kho thành công");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/inventory/low-stock")
    public ResponseEntity<List<Product>> getLowStock() {
        return ResponseEntity.ok(inventoryService.getLowStockProducts());
    }
}