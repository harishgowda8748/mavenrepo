package com.gym.service;

import com.gym.dto.PaymentResponse;
import com.gym.dto.ReportSummary;
import com.gym.repository.MemberRepository;
import com.gym.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReportService {
    private final MemberRepository members;
    private final PaymentRepository payments;

    public ReportService(MemberRepository members, PaymentRepository payments) {
        this.members = members;
        this.payments = payments;
    }

    public ReportSummary summary() {
        Long revenue = payments.totalRevenue();
        long total = members.count();
        long active = members.countByEndDateGreaterThanEqual(LocalDate.now());
        return new ReportSummary(revenue == null ? 0 : revenue, total, active, total - active);
    }

    public List<PaymentResponse> payments() {
        return payments.findAllByOrderByIdDesc().stream().map(PaymentResponse::from).toList();
    }
}
