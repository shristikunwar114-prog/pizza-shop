package com.pizzashop.model;

public class Pizza {
    public enum Type {
        CHEESE, VEGETARIAN, MEAT_LOVER
    }

    public enum Size {
        SMALL, MEDIUM, LARGE
    }

    private Type type;
    private Size size;
    private int quantity;

    public Pizza(Type type, Size size, int quantity) {
        this.type = type;
        this.size = size;
        this.quantity = quantity;
    }

    public double calculatePrice() {
        double basePrice;
        switch (type) {
            case CHEESE:
                basePrice = 10.99;
                break;
            case VEGETARIAN:
                basePrice = 11.99;
                break;
            case MEAT_LOVER:
                basePrice = 13.99;
                break;
            default:
                basePrice = 0.0;
        }

        // apply size multiplier
        switch (size) {
            case MEDIUM:
                basePrice *= 1.2;
                break;
            case LARGE:
                basePrice *= 1.4;
                break;
        }

        return basePrice * quantity;
    }

    public String getDisplayName() {
        switch (type) {
            case CHEESE: return "Cheese Pizza";
            case VEGETARIAN: return "Vegetarian Pizza";
            case MEAT_LOVER: return "Meat Lover's Pizza";
            default: return type.toString();
        }
    }

    public String getSizeLabel() {
        return size.name().charAt(0) + size.name().substring(1).toLowerCase();
    }

    public Type getType() { return type; }
    public Size getSize() { return size; }
    public int getQuantity() { return quantity; }
}