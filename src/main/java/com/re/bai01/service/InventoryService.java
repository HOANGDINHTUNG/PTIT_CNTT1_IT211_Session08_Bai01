package com.re.bai01.service;

public interface InventoryService {
    void stockIn(String sku, Integer quantity, String username, String role);

    void stockOut(String sku, Integer quantity, String username, String role);

    String inspectInventory(String username, String role);

    void deleteProduct(Long id, String username , String role);
}
