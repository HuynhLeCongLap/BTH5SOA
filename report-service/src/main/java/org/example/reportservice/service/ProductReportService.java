package org.example.reportservice.service;

import org.example.reportservice.model.ProductReport;
import org.example.reportservice.repository.ProductReportRepository;
import org.example.reportservice.repository.OrderReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductReportService {

    private final ProductReportRepository productReportRepository;
    private final OrderReportRepository orderReportRepository;

    public ProductReportService(
            ProductReportRepository productReportRepository,
            OrderReportRepository orderReportRepository
    ) {
        this.productReportRepository = productReportRepository;
        this.orderReportRepository = orderReportRepository;
    }

    // ================= GET =================

    public List<ProductReport> getAll() {
        return productReportRepository.findAll();
    }

    public ProductReport getById(int id) {
        return productReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product report not found"));
    }

    public List<ProductReport> getByOrderId(int orderId) {

        var orderReport = orderReportRepository.findAll()
                .stream()
                .filter(or -> or.getOrderId() == orderId)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Order report not found"));

        return productReportRepository.findByOrderReportId(orderReport.getId());
    }

    // ================= DELETE =================

    public void delete(int id) {
        productReportRepository.deleteById(id);
    }
}
