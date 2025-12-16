package org.example.reportservice.model;

import javax.persistence.*;

@Entity
@Table(name = "orders_reports")
public class OrderReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int orderId;
    private double totalRevenue;
    private double totalCost;
    private double totalProfit;

    public OrderReport() {}

    public OrderReport(int orderId, double revenue, double cost) {
        this.orderId = orderId;
        this.totalRevenue = revenue;
        this.totalCost = cost;
        this.totalProfit = revenue - cost;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public double getTotalProfit() {
        return totalProfit;
    }

    public void setTotalProfit(double totalProfit) {
        this.totalProfit = totalProfit;
    }
}
