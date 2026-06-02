package com.re.bai01.service.impl;

import com.re.bai01.entity.Product;
import com.re.bai01.repository.ProductRepository;
import com.re.bai01.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final ProductRepository productRepository;

    @Override
    @Transactional
    public void stockIn(String sku, Integer quantity, String username, String role) {
        int updateRows = productRepository.increaseStock(sku, quantity);

        if(updateRows == 0){
            throw new RuntimeException("Không tìm thấy sản phẩm có mã SKU:"+sku);
        }
    }

    @Override
    @Transactional
    public void stockOut(String sku, Integer quantity, String username, String role) {
        int updateRows = productRepository.decreaseStock(sku, quantity);

        if(updateRows == 0){
            Product product = productRepository.findBySku(sku)
                    .orElseThrow(()->new RuntimeException("Không có tìm thấy sản phẩm có mã sku: "+ sku));

            if(product.getQuantity() < quantity){
                throw new RuntimeException("Xuất kho thất bại: Số lượng vượt quá số lượng hiện có trong kho!");
            }
        }
    }

    @Override
    @Transactional(readOnly = true)
    public String inspectInventory(String username, String role) {
        long totalItems = productRepository.count();
        double totalValue = productRepository.findAll().stream()
                .mapToDouble(p -> p.getQuantity()*p.getPrice())
                .sum();
        return String.format("Tổng mặt hàng: %d, Tổng giá trị trong kho: %.2f VNĐ", totalItems, totalValue);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        if(!productRepository.existsById(id)){
            throw new RuntimeException("Sản phẩm không tồn tại với Id: "+id);
        }

        productRepository.deleteById(id);
    }
}
