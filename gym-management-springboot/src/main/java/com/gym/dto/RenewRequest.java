package com.gym.dto;

import com.gym.entity.MembershipPlan;
import jakarta.validation.constraints.NotNull;

public record RenewRequest(@NotNull MembershipPlan plan) {
}
