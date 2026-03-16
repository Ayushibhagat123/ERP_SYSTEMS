package com.example.erp.purchaseorder;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PurchaseOrderService {

    private final PurchaseOrderRepository repository;

    public PurchaseOrderService(PurchaseOrderRepository repository) {
        this.repository = repository;
    }

    public PurchaseOrder create(PurchaseOrder po) {
        po.setStatus("CREATED");
        return repository.save(po);
    }

    public List<PurchaseOrder> getAll() {
        return repository.findAll();
    }

    public PurchaseOrder markReceived(Long id) {
        PurchaseOrder po = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("PO not found"));
        po.setStatus("RECEIVED");
        return repository.save(po);
    }
}
