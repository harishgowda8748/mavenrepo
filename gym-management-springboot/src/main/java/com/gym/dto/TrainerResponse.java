package com.gym.dto;

import com.gym.entity.Trainer;

public record TrainerResponse(Long id, String name, String specialization, String phone) {
    public static TrainerResponse from(Trainer t) {
        return new TrainerResponse(t.getId(), t.getName(), t.getSpecialization(), t.getPhone());
    }
}
