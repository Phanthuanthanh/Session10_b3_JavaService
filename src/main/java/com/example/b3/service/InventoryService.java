package com.example.b3.service;

import com.example.b3.dto.InventoryRequest;
import com.example.b3.dto.KeeperRequest;
import com.example.b3.dto.ProductRequest;
import com.example.b3.entity.Product;
import com.example.b3.entity.WarehouseKeeper;
import com.example.b3.repository.ProductRepository;
import com.example.b3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    public Product createProduct(ProductRequest request) {
        Product p = new Product(null, request.getName(), request.getQuantity(), request.getSku());
        return productRepository.save(p);
    }

    public WarehouseKeeper createKeeper(KeeperRequest request) {
        WarehouseKeeper wk = new WarehouseKeeper(null, request.getFullName(), request.getStaffCode());
        return keeperRepository.save(wk);
    }

    @Transactional
    public void importProduct(InventoryRequest request) {
        validateKeeper(request.getKeeperId());
        if (!productRepository.existsBySku(request.getSku())) {
            throw new IllegalArgumentException("Không tìm thấy mã SKU: " + request.getSku());
        }
        productRepository.importProductBySku(request.getSku(), request.getQuantity());
    }

    @Transactional
    public void exportProduct(InventoryRequest request) {
        validateKeeper(request.getKeeperId());

        Long currentQty = productRepository.getQuantityBySku(request.getSku())
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy mã SKU: " + request.getSku()));

        if (request.getQuantity() > currentQty) {
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }

        if (request.getQuantity() == 9999) {
            try { Thread.sleep(600); } catch (InterruptedException ignored) {}
        }

        productRepository.exportProductBySku(request.getSku(), request.getQuantity());
    }

    public List<Product> getLowStockProducts() {
        return productRepository.findByQuantityLessThan(5L);
    }

    private void validateKeeper(Long keeperId) {
        if (!keeperRepository.existsById(keeperId)) {
            throw new IllegalArgumentException("Không tìm thấy mã nhân viên kho: " + keeperId);
        }
    }
}