package com.example.erp.invoice;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/invoices")
@CrossOrigin
public class InvoiceController {

    private final InvoiceService service;
    private final InvoicePdfService pdfService;
    private final InvoiceRepository repo;

    public InvoiceController(
            InvoiceService service,
            InvoicePdfService pdfService,
            InvoiceRepository repo) {
        this.service = service;
        this.pdfService = pdfService;
        this.repo = repo;
    }

    @PostMapping("/{salesOrderId}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public Invoice generate(@PathVariable Long salesOrderId) {
        return service.generate(salesOrderId);
    }

    @GetMapping("/{id}/pdf")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<byte[]> download(@PathVariable Long id) {

        Invoice invoice = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Invoice not found"));

        byte[] pdf = pdfService.generate(invoice);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=invoice_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
