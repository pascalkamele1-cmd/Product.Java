import java.util.Scanner;

class Product {
    private String name;
    private double price;

    // Constructor
    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Method to apply discount
    void applyDiscount(double percentage) {
        if (percentage > 0 && percentage <= 100) {
            price = price - (price * percentage / 100);
        }
    }

    // Method to get price
    double getPrice() {
        return price;
    }
}
