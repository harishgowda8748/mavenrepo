package com.gym.controller;

import com.gym.dto.PaymentResponse;
import com.gym.dto.PlanResponse;
import com.gym.dto.ReportSummary;
import com.gym.entity.MembershipPlan;
import com.gym.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ReportController {
    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/plans")
    public List<PlanResponse> plans() {
        return Arrays.stream(MembershipPlan.values())
                .map(p -> new PlanResponse(p.name(), p.getMonths(), p.getPrice()))
                .toList();
    }

    @GetMapping("/reports/summary")
    public ReportSummary summary() {
        return service.summary();
    }

    @GetMapping("/reports/payments")
    public List<PaymentResponse> payments() {
        return service.payments();
    }
}
