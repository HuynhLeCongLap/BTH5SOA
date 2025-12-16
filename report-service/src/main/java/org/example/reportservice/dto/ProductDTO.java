package org.example.reportservice.dto;

public class ProductDTO {

    private Long id;
    private String name;
    private double price;
    private Double cost; // Giá nhập để tính profit
    private int quantity;

    public ProductDTO() {}

    public ProductDTO(Long id, String name, double price, double cost, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.cost = cost;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
