package com.winzone.app;

public class BuyTokens {
    private String uid;
    private int amount;
    private String paymentStatus;
    private long timestamp;

    public BuyTokens() {
        // Required for Firebase
    }

    public BuyTokens(String uid, int amount, String paymentStatus, long timestamp) {
        this.uid = uid;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.timestamp = timestamp;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
