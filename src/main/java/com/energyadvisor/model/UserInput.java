package com.energyadvisor.model;

public class UserInput {
    private double acHours;
    private double tvHours;
    private double fridgeHours;
    private int usageTime;
    private double monthlyBill;

    public double getAcHours() { return acHours; }
    public void setAcHours(double acHours) { this.acHours = acHours; }

    public double getTvHours() { return tvHours; }
    public void setTvHours(double tvHours) { this.tvHours = tvHours; }

    public double getFridgeHours() { return fridgeHours; }
    public void setFridgeHours(double fridgeHours) { this.fridgeHours = fridgeHours; }

    public int getUsageTime() { return usageTime; }
    public void setUsageTime(int usageTime) { this.usageTime = usageTime; }

    public double getMonthlyBill() { return monthlyBill; }
    public void setMonthlyBill(double monthlyBill) { this.monthlyBill = monthlyBill; }
}
