package com.inventory.factory;

import com.inventory.entity.InventoryBatch;
import com.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Component;

@Component("DEFAULT")
public class DefaultInventoryHandler implements InventoryHandler {

    private final InventoryRepository repository;

    public DefaultInventoryHandler(InventoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public void updateInventory(InventoryBatch batch) {
        repository.save(batch);
    }
}
