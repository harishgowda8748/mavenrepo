package com.gym.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

/** One row per membership purchase or renewal. Kept even if the member is later deleted. */
@Entity
@Table(name = "payments")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long memberId;
    private String memberName;

    @Enumerated(EnumType.STRING)
    private MembershipPlan plan;

    private long amount;
    private LocalDate paidOn;

    public Payment() {}

    public Payment(Long memberId, String memberName, MembershipPlan plan, long amount, LocalDate paidOn) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.plan = plan;
        this.amount = amount;
        this.paidOn = paidOn;
    }

    public Long getId() { return id; }
    public Long getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
    public MembershipPlan getPlan() { return plan; }
    public long getAmount() { return amount; }
    public LocalDate getPaidOn() { return paidOn; }
}
