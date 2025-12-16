package org.example.reportservice.controller;

import org.example.reportservice.model.ProductReport;
import org.example.reportservice.service.OrderReportService;
import org.example.reportservice.service.ProductReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports/products")
public class ProductReportController {

    private final ProductReportService service;
    private final OrderReportService orderReportService;

    public ProductReportController(ProductReportService service, OrderReportService orderReportService) {
        this.service = service;
        this.orderReportService = orderReportService;
    }

    @GetMapping
    public List<ProductReport> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ProductReport getById(@PathVariable int id) {
        return service.getById(id);
    }

    @GetMapping("/by-order/{orderId}") // ✅ thêm
    public List<ProductReport> getByOrderId(@PathVariable int orderId) {
        return service.getByOrderId(orderId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.delete(id);
    }

    @PostMapping
    public ResponseEntity<String> createProductReports() {
        orderReportService.generateReportsForAllOrders();
        return ResponseEntity.ok("Product reports generated via order reports");
    }
}
