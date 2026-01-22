package com.inventory.controller;


import com.inventory.entity.InventoryBatch;
import com.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService service;

    public InventoryController(InventoryService service) {
        this.service = service;
    }

    // GET /inventory/{productId}
    @GetMapping("/{productId}")
    public ResponseEntity<List<InventoryBatch>> getInventory(@PathVariable String productId) {
        return ResponseEntity.ok(service.getBatchesByProduct(productId));
    }

    // POST /inventory/update
    @PostMapping("/update")
    public ResponseEntity<String> updateInventory(@RequestBody InventoryBatch batch) {
        service.updateInventory(batch);
        return ResponseEntity.ok("Inventory updated");
    }
}
