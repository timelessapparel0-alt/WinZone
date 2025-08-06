package com.winzone.app;

public class Withdraw {
    private String uid;
    private int amount;
    private String upiId;
    private long timestamp;

    public Withdraw() {
        // Required for Firebase
    }

    public Withdraw(String uid, int amount, String upiId, long timestamp) {
        this.uid = uid;
        this.amount = amount;
        this.upiId = upiId;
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

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
