package com.inventory.factory;

import com.inventory.entity.InventoryBatch;

public interface InventoryHandler {
    void updateInventory(InventoryBatch batch);
}
