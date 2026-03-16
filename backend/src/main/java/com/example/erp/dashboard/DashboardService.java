package com.example.erp.dashboard;

import com.example.erp.invoice.InvoiceRepository;
import com.example.erp.product.ProductRepository;
import com.example.erp.salesorder.SalesOrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DashboardService {

    private final InvoiceRepository invoiceRepo;
    private final ProductRepository productRepo;
    private final SalesOrderRepository salesRepo;

    public DashboardService(
            InvoiceRepository invoiceRepo,
            ProductRepository productRepo,
            SalesOrderRepository salesRepo) {
        this.invoiceRepo = invoiceRepo;
        this.productRepo = productRepo;
        this.salesRepo = salesRepo;
    }

    public DashboardStats getStats() {

        double totalSales = invoiceRepo.findAll()
                .stream()
                .mapToDouble(i -> i.getAmount())
                .sum();

        long pendingInvoices = invoiceRepo.findAll()
                .stream()
                .filter(i -> "GENERATED".equals(i.getStatus()))
                .count();

        long lowStock = productRepo.findAll()
                .stream()
                .filter(p -> p.getStock() < 10)
                .count();

        long totalOrders = salesRepo.count();

        DashboardStats stats = new DashboardStats();
        stats.setTotalSales(totalSales);
        stats.setPendingInvoices(pendingInvoices);
        stats.setLowStockProducts(lowStock);
        stats.setTotalOrders(totalOrders);

        return stats;
    }
}
