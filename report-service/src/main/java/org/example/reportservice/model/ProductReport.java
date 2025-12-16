package org.example.reportservice.model;

import javax.persistence.*;

@Entity
@Table(name = "product_reports")
public class ProductReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int orderReportId;
    private int productId;
    private int totalSold;
    private double revenue;
    private double cost;
    private double profit;

    public ProductReport() {}

    public ProductReport(
            int orderReportId,
            int productId,
            int sold,
            double revenue,
            double cost
    ) {
        this.orderReportId = orderReportId;
        this.productId = productId;
        this.totalSold = sold;
        this.revenue = revenue;
        this.cost = cost;
        this.profit = revenue - cost;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderReportId() {
        return orderReportId;
    }

    public void setOrderReportId(int orderReportId) {
        this.orderReportId = orderReportId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getTotalSold() {
        return totalSold;
    }

    public void setTotalSold(int totalSold) {
        this.totalSold = totalSold;
    }

    public double getRevenue() {
        return revenue;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getProfit() {
        return profit;
    }

    public void setProfit(double profit) {
        this.profit = profit;
    }
}
