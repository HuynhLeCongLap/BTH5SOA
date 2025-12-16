package org.example.reportservice.controller;

import org.example.reportservice.model.OrderReport;
import org.example.reportservice.model.ProductReport;
import org.example.reportservice.service.OrderReportService;
import org.example.reportservice.service.ProductReportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/reports")
public class ReportPageController {

    private final OrderReportService orderReportService;
    private final ProductReportService productReportService;

    public ReportPageController(OrderReportService orderReportService, ProductReportService productReportService) {
        this.orderReportService = orderReportService;
        this.productReportService = productReportService;
    }

    @GetMapping("/orders-page")
    public String ordersPage(Model model) {
        List<OrderReport> orders = orderReportService.getAllOrderReports();
        model.addAttribute("orders", orders);
        return "orders-page";
    }

    @GetMapping("/products-page")
    public String productsPage(Model model) {
        List<ProductReport> products = productReportService.getAll();
        model.addAttribute("products", products);
        return "products-page";
    }
}
