package org.example.reportservice.controller;

import org.example.reportservice.model.OrderReport;
import org.example.reportservice.service.OrderReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reports/orders")
public class OrderReportController {

    private final OrderReportService reportService;

    public OrderReportController(OrderReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping
    public List<OrderReport> getAllOrderReports() {
        return reportService.getAllOrderReports();
    }

    @GetMapping("/{id}")
    public OrderReport getOrderReport(@PathVariable int id) {
        return reportService.getOrderReportById(id);
    }

    @PostMapping
    public Object createOrderReport(@RequestParam(required = false) Integer orderId) {
        if (orderId != null) {
            return reportService.createOrderReport(orderId);
        } else {
            reportService.generateReportsForAllOrders();
            return "Order reports generated for all orders";
        }
    }

    @DeleteMapping("/{id}")
    public void deleteOrderReport(@PathVariable int id) {
        reportService.deleteOrderReport(id);
    }
}

