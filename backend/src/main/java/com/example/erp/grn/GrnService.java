package com.example.erp.grn;

import com.example.erp.purchaseorder.PurchaseOrder;
import com.example.erp.purchaseorder.PurchaseOrderRepository;
import com.example.erp.product.Product;
import com.example.erp.product.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class GrnService {

    private final GrnRepository grnRepo;
    private final PurchaseOrderRepository poRepo;
    private final ProductRepository productRepo;

    public GrnService(
            GrnRepository grnRepo,
            PurchaseOrderRepository poRepo,
            ProductRepository productRepo) {
        this.grnRepo = grnRepo;
        this.poRepo = poRepo;
        this.productRepo = productRepo;
    }

    public Grn receive(Long poId, int qty) {

        // Fetch Purchase Order
        PurchaseOrder po = poRepo.findById(poId)
                .orElseThrow(() -> new RuntimeException("PO not found"));

        // Fetch Product
        Product product = productRepo.findById(po.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Update product stock
        product.setStock(product.getStock() + qty);
        productRepo.save(product);

        // Update PO status
        po.setStatus("RECEIVED");
        poRepo.save(po);

        // Save GRN
        Grn grn = new Grn();
        grn.setPurchaseOrderId(poId);
        grn.setReceivedQty(qty);

        return grnRepo.save(grn);
    }
}
