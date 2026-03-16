package com.example.erp.purchaseorder;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/purchase-orders")
@CrossOrigin
public class PurchaseOrderController {

    private final PurchaseOrderService service;

    public PurchaseOrderController(PurchaseOrderService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public PurchaseOrder create(@RequestBody PurchaseOrder po) {
        return service.create(po);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public List<PurchaseOrder> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}/receive")
    @PreAuthorize("hasRole('ADMIN')")
    public PurchaseOrder receive(@PathVariable Long id) {
        return service.markReceived(id);
    }
}
