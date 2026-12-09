package com.gym.dto;

import jakarta.validation.constraints.NotBlank;

public record TrainerRequest(@NotBlank String name, @NotBlank String specialization, String phone) {
}
