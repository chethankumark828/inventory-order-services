package com.inventory.service;

import com.inventory.entity.InventoryBatch;
import com.inventory.factory.InventoryHandlerFactory;
import com.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    private final InventoryRepository repository;
    private final InventoryHandlerFactory factory;

    public InventoryService(InventoryRepository repository,
                            InventoryHandlerFactory factory) {
        this.repository = repository;
        this.factory = factory;
    }

    public List<InventoryBatch> getBatchesByProduct(String productId) {
        return repository.findByProductIdOrderByExpiryDateAsc(productId);
    }

    public void updateInventory(InventoryBatch batch) {
        factory.getHandler("DEFAULT").updateInventory(batch);
    }
}
