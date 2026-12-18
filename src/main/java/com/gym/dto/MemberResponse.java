package com.gym.dto;

import com.gym.entity.Member;
import com.gym.entity.MembershipPlan;
import com.gym.entity.Trainer;

import java.time.LocalDate;

public record MemberResponse(Long id, String name, String phone, String email, MembershipPlan plan,
                             LocalDate startDate, LocalDate endDate, boolean active,
                             Long trainerId, String trainerName) {

    public static MemberResponse from(Member m) {
        Trainer t = m.getTrainer();
        return new MemberResponse(m.getId(), m.getName(), m.getPhone(), m.getEmail(), m.getPlan(),
                m.getStartDate(), m.getEndDate(), !LocalDate.now().isAfter(m.getEndDate()),
                t == null ? null : t.getId(), t == null ? null : t.getName());
    }
}
