package com.order.service.service;

import com.order.service.OrderRepository;
import com.order.service.dto.InventoryBatch;
import com.order.service.dto.OrderRequest;
import com.order.service.entity.OrderEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final RestTemplate restTemplate;
    private final String inventoryBaseUrl;

    public OrderService(OrderRepository repository,
                        RestTemplate restTemplate,
                        @Value("${inventory.base-url}") String inventoryBaseUrl) {
        this.repository = repository;
        this.restTemplate = restTemplate;
        this.inventoryBaseUrl = inventoryBaseUrl;
    }

    public OrderEntity placeOrder(OrderRequest request) {

        String url = inventoryBaseUrl + "/inventory/" + request.getProductId();
        InventoryBatch[] batches =
                restTemplate.getForObject(url, InventoryBatch[].class);

        if (batches == null || batches.length == 0) {
            throw new RuntimeException("No stock available");
        }

        int remaining = request.getQuantity();

        for (InventoryBatch batch : batches) {
            if (remaining <= 0) break;

            int used = Math.min(batch.getQuantity(), remaining);
            batch.setQuantity(batch.getQuantity() - used);
            remaining -= used;

            restTemplate.postForObject(
                    inventoryBaseUrl + "/inventory/update",
                    batch,
                    String.class
            );
        }

        if (remaining > 0) {
            throw new RuntimeException("Insufficient stock");
        }

        OrderEntity order = new OrderEntity(request.getProductId(),request.getQuantity(),"PLACED");
        return repository.save(order);
    }
}
