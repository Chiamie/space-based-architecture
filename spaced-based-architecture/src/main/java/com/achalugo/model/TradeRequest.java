package com.achalugo.model;

public class TradeRequest {
    private String userId;
    private String produce;
    private int quantity;

    public TradeRequest(String userId, String produce, int quantity) {
        this.userId = userId;
        this.produce = produce;
        this.quantity = quantity;
    }

    public String getUserId() { return userId; }
    public String getProduce() { return produce; }
    public int getQuantity() { return quantity; }

}
