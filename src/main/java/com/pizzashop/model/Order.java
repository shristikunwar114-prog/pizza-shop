package com.pizzashop.model;

public class Order {
    private static final double TAX_RATE = 0.13;
    private static final double BULK_DISCOUNT_RATE = 0.10;
    private static final int BULK_DISCOUNT_THRESHOLD = 5;
    private Customer customer;
    private Pizza pizza;
    private String orderId;
    private static int orderCounter = 0;

    public Order(Customer customer, Pizza pizza) {
        this.customer = customer;
        this.pizza = pizza;
        this.orderId = generateOrderId();
    }

    private String generateOrderId() {
        return "ORD" + String.format("%04d", ++orderCounter);
    }

    public boolean isEligibleForBulkDiscount() {
        return pizza.getQuantity() >= BULK_DISCOUNT_THRESHOLD;
    }

    public double calculateDiscount() {
        return isEligibleForBulkDiscount() ? pizza.calculatePrice() * BULK_DISCOUNT_RATE : 0.0;
    }

    public double calculateTotalBeforeTax() {
        return pizza.calculatePrice() - calculateDiscount();
    }

    public double calculateTax() {
        return calculateTotalBeforeTax() * TAX_RATE;
    }

    public double calculateTotalWithTax() {
        return calculateTotalBeforeTax() + calculateTax();
    }

    public String generateOrderSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Order ID: ").append(orderId).append("\n");
        summary.append("Customer Name: ").append(customer.getName()).append("\n");
        summary.append("Customer Phone: ").append(customer.getPhone()).append("\n");
        summary.append("Pizza Type: ").append(pizza.getDisplayName()).append("\n");
        summary.append("Pizza Size: ").append(pizza.getSizeLabel()).append("\n");
        summary.append("Quantity: ").append(pizza.getQuantity()).append("\n");
        summary.append(String.format("Subtotal: $%.2f\n", pizza.calculatePrice()));
        if (isEligibleForBulkDiscount()) {
            summary.append(String.format("Bulk Discount (10%%): -$%.2f\n", calculateDiscount()));
        }
        summary.append(String.format("Total before tax: $%.2f\n", calculateTotalBeforeTax()));
        summary.append(String.format("Tax (13%%): $%.2f\n", calculateTax()));
        summary.append(String.format("Total to be paid: $%.2f", calculateTotalWithTax()));
        return summary.toString();
    }

    // getters
    public Customer getCustomer() {
        return customer;
    }

    public Pizza getPizza() {
        return pizza;
    }

    public String getOrderId() {
        return orderId;
    }
}