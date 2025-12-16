package org.example.reportservice.service;

import org.example.reportservice.client.OrderClient;
import org.example.reportservice.client.ProductClient;
import org.example.reportservice.dto.OrderDTO;
import org.example.reportservice.dto.OrderItemDTO;
import org.example.reportservice.dto.ProductDTO;
import org.example.reportservice.model.OrderReport;
import org.example.reportservice.model.ProductReport;
import org.example.reportservice.repository.OrderReportRepository;
import org.example.reportservice.repository.ProductReportRepository;
import org.springframework.context.event.EventListener;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
public class OrderReportService {

    private final OrderReportRepository orderReportRepository;
    private final ProductReportRepository productReportRepository;
    private final OrderClient orderClient;
    private final ProductClient productClient;

    public OrderReportService(
            OrderReportRepository orderReportRepository,
            ProductReportRepository productReportRepository,
            OrderClient orderClient,
            ProductClient productClient
    ) {
        this.orderReportRepository = orderReportRepository;
        this.productReportRepository = productReportRepository;
        this.orderClient = orderClient;
        this.productClient = productClient;
    }

    // ================= GET =================

    public List<OrderReport> getAllOrderReports() {
        return orderReportRepository.findAll();
    }

    public OrderReport getOrderReportById(int id) {
        return orderReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order report not found"));
    }

    // ================== Scheduler ==================
    // Tự động tạo báo cáo cho tất cả đơn hàng mỗi 5 phút
    @Scheduled(fixedRate = 300000) // 5 phút
    public void generateReportsForAllOrders() {
        System.out.println("Scheduler: bắt đầu tạo báo cáo cho tất cả đơn hàng");
        try {
            List<OrderDTO> orders = orderClient.getAllOrders(); // giả sử Order API trả danh sách
            if (orders == null) return;
            for (OrderDTO order : orders) {
                if (order == null || order.getId() == null) continue;
                createOrderReport(order.getId().intValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Trigger once when application is ready so DB is populated from other services
    @EventListener(ApplicationReadyEvent.class)
    public void onStartupGenerateReports() {
        new Thread(this::generateReportsForAllOrders).start();
    }

    @Transactional
    public OrderReport createOrderReport(int orderId) {
        OrderDTO order = orderClient.getOrderById(orderId);
        if (order == null) return null;

        double totalRevenue = order.getTotalAmount() != null ? order.getTotalAmount() : 0;
        double totalCost = 0;

        if (order.getItems() != null) {
            for (OrderItemDTO item : order.getItems()) {
                if (item == null || item.getQuantity() == null || item.getQuantity() <= 0) continue;
                ProductDTO product = productClient.getProductById(item.getProductId());
                if (product == null) continue;
                totalCost += product.getCost() * item.getQuantity();
            }
        }

        OrderReport orderReport = new OrderReport(orderId, totalRevenue, totalCost);
        OrderReport savedOrderReport = orderReportRepository.save(orderReport);

        if (order.getItems() != null) {
            for (OrderItemDTO item : order.getItems()) {
                if (item == null || item.getQuantity() == null || item.getQuantity() <= 0) continue;
                ProductDTO product = productClient.getProductById(item.getProductId());
                if (product == null) continue;

                double revenue = (item.getUnitPrice() != null ? item.getUnitPrice() : 0) * item.getQuantity();
                double cost = product.getCost() * item.getQuantity();

                ProductReport productReport = new ProductReport(
                        savedOrderReport.getId(),
                        item.getProductId().intValue(),
                        item.getQuantity(),
                        revenue,
                        cost
                );
                productReport.setProfit(revenue - cost);

                productReportRepository.save(productReport);
            }
        }

        return savedOrderReport;
    }

    // ================= DELETE =================

    @Transactional
    public void deleteOrderReport(int id) {
        if (!orderReportRepository.existsById(id)) {
            throw new RuntimeException("Order report not found");
        }
        // delete product reports associated
        productReportRepository.deleteByOrderReportId(id);
        orderReportRepository.deleteById(id);
    }
}
