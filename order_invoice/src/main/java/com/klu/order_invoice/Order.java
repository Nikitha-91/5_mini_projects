package com.klu.order_invoice;

import java.util.List;

public class Order {

    private String orderId;
    private String customerName;
    private double discountRate;
    private List<OrderItem> items;

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setDiscountRate(double discountRate) {
        this.discountRate = discountRate;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    // 🔥 THIS METHOD IS REQUIRED
    public void printInvoice() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("---------------------------");

        double total = 0;
        for (OrderItem it : items) {
            double line = it.lineTotal();
            total += line;
            System.out.println(it.getProduct() + " x" + it.getQty() +
                    " @ " + it.getPrice() + " = " + line);
        }

        double discount = total * (discountRate / 100);
        System.out.println("---------------------------");
        System.out.println("Total: " + total);
        System.out.println("Discount (" + discountRate + "%): " + discount);
        System.out.println("Payable Amount: " + (total - discount));
    }
}
