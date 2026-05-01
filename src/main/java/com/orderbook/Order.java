package com.orderbook;

public class Order {
    private final int id;
    private final int price;
    private int remainingQuantity;
    private final int timestamp;
    private final Side side;

    public Order(int id, int price, int remainingQuantity, int timestamp, Side side) {
        this.id = id;
        this.price = price;
        this.remainingQuantity = remainingQuantity;
        this.timestamp = timestamp;
        this.side = side;
    }

    public void updateQuantity(int quantity) {
        this.remainingQuantity -= quantity;
    }

    // getters
    public int getId() { return this.id; }
    public int getPrice() { return this.price; }
    public int getRemainingQuantity() { return this.remainingQuantity; }
    public int getTimestamp() { return this.timestamp; }
    public Side getSide() { return this.side; }

}


public enum Side {BUY, SELL}