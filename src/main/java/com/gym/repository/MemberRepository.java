package com.gym.repository;

import com.gym.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByEndDateLessThanEqualOrderByEndDateAsc(LocalDate date);

    List<Member> findByTrainerId(Long trainerId);

    long countByEndDateGreaterThanEqual(LocalDate date);
}
