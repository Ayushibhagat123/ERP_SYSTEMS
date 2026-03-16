package com.example.erp.salesorder;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SalesOrderService {

    private final SalesOrderRepository repository;

    public SalesOrderService(SalesOrderRepository repository) {
        this.repository = repository;
    }

    public SalesOrder create(SalesOrder order) {
        order.setStatus("CREATED");
        return repository.save(order);
    }

    public List<SalesOrder> getAll() {
        return repository.findAll();
    }

    public SalesOrder updateStatus(Long id, String status) {
        SalesOrder order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return repository.save(order);
    }
}
