package com.gym.dto;

import com.gym.entity.MembershipPlan;
import com.gym.entity.Payment;

import java.time.LocalDate;

public record PaymentResponse(Long id, Long memberId, String memberName, MembershipPlan plan,
                              long amount, LocalDate paidOn) {
    public static PaymentResponse from(Payment p) {
        return new PaymentResponse(p.getId(), p.getMemberId(), p.getMemberName(), p.getPlan(),
                p.getAmount(), p.getPaidOn());
    }
}
