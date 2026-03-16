package com.example.erp.invoice;

import com.example.erp.salesorder.SalesOrder;
import com.example.erp.salesorder.SalesOrderRepository;
import com.example.erp.product.Product;
import com.example.erp.product.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepo;
    private final SalesOrderRepository orderRepo;
    private final ProductRepository productRepo;

    public InvoiceService(
            InvoiceRepository invoiceRepo,
            SalesOrderRepository orderRepo,
            ProductRepository productRepo) {
        this.invoiceRepo = invoiceRepo;
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    public Invoice generate(Long salesOrderId) {

        SalesOrder order = orderRepo.findById(salesOrderId)
                .orElseThrow(() -> new RuntimeException("Sales order not found"));

        Product product = productRepo.findById(order.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        double amount = order.getQuantity() * product.getPrice();

        Invoice invoice = new Invoice();
        invoice.setSalesOrderId(salesOrderId);
        invoice.setAmount(amount);
        invoice.setStatus("GENERATED");

        order.setStatus("INVOICED");
        orderRepo.save(order);

        return invoiceRepo.save(invoice);
    }
}
