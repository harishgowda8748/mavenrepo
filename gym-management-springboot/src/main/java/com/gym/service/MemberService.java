package com.gym.service;

import com.gym.dto.MemberRequest;
import com.gym.dto.MemberResponse;
import com.gym.entity.Member;
import com.gym.entity.MembershipPlan;
import com.gym.entity.Payment;
import com.gym.entity.Trainer;
import com.gym.exception.NotFoundException;
import com.gym.repository.MemberRepository;
import com.gym.repository.PaymentRepository;
import com.gym.repository.TrainerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class MemberService {
    private final MemberRepository members;
    private final TrainerRepository trainers;
    private final PaymentRepository payments;

    public MemberService(MemberRepository members, TrainerRepository trainers, PaymentRepository payments) {
        this.members = members;
        this.trainers = trainers;
        this.payments = payments;
    }

    public MemberResponse create(MemberRequest req) {
        LocalDate today = LocalDate.now();
        Member m = new Member();
        m.setName(req.name().trim());
        m.setPhone(req.phone());
        m.setEmail(req.email().trim());
        m.setPlan(req.plan());
        m.setStartDate(today);
        m.setEndDate(today.plusMonths(req.plan().getMonths()));
        m = members.save(m);
        recordPayment(m, req.plan(), today);
        return MemberResponse.from(m);
    }

    @Transactional(readOnly = true)
    public List<MemberResponse> findAll() {
        return members.findAll().stream().map(MemberResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public MemberResponse findById(Long id) {
        return MemberResponse.from(get(id));
    }

    /** Members whose membership ends within the next {@code days} days, including already expired ones. */
    @Transactional(readOnly = true)
    public List<MemberResponse> findExpiring(int days) {
        return members.findByEndDateLessThanEqualOrderByEndDateAsc(LocalDate.now().plusDays(days))
                .stream().map(MemberResponse::from).toList();
    }

    /** Extends from the current end date if still active, otherwise restarts from today. */
    public MemberResponse renew(Long id, MembershipPlan plan) {
        Member m = get(id);
        LocalDate today = LocalDate.now();
        LocalDate base = m.getEndDate();
        if (base.isBefore(today)) {
            base = today;
            m.setStartDate(today);
        }
        m.setPlan(plan);
        m.setEndDate(base.plusMonths(plan.getMonths()));
        recordPayment(m, plan, today);
        return MemberResponse.from(m);
    }

    public MemberResponse assignTrainer(Long memberId, Long trainerId) {
        Member m = get(memberId);
        Trainer t = trainers.findById(trainerId)
                .orElseThrow(() -> new NotFoundException("Trainer not found: " + trainerId));
        m.setTrainer(t);
        return MemberResponse.from(m);
    }

    public void delete(Long id) {
        members.delete(get(id));
    }

    private Member get(Long id) {
        return members.findById(id).orElseThrow(() -> new NotFoundException("Member not found: " + id));
    }

    private void recordPayment(Member m, MembershipPlan plan, LocalDate date) {
        payments.save(new Payment(m.getId(), m.getName(), plan, plan.getPrice(), date));
    }
}
