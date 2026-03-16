package com.example.erp.grn;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/grn")
@CrossOrigin
public class GrnController {

    private final GrnService service;

    public GrnController(GrnService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Grn receive(@RequestBody GrnRequest req) {
        return service.receive(req.getPurchaseOrderId(), req.getReceivedQty());
    }
}
