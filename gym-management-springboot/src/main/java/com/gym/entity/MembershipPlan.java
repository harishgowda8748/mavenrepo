package com.gym.entity;

public enum MembershipPlan {
    MONTHLY(1, 1500),
    QUARTERLY(3, 4000),
    HALF_YEARLY(6, 7500),
    YEARLY(12, 14000);

    private final int months;
    private final long price;

    MembershipPlan(int months, long price) {
        this.months = months;
        this.price = price;
    }

    public int getMonths() { return months; }

    /** Price in INR. */
    public long getPrice() { return price; }
}
