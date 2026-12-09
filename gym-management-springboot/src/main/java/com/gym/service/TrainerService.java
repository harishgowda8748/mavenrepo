package com.gym.service;

import com.gym.dto.TrainerRequest;
import com.gym.dto.TrainerResponse;
import com.gym.entity.Member;
import com.gym.entity.Trainer;
import com.gym.exception.NotFoundException;
import com.gym.repository.MemberRepository;
import com.gym.repository.TrainerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TrainerService {
    private final TrainerRepository trainers;
    private final MemberRepository members;

    public TrainerService(TrainerRepository trainers, MemberRepository members) {
        this.trainers = trainers;
        this.members = members;
    }

    public TrainerResponse create(TrainerRequest req) {
        Trainer t = new Trainer();
        t.setName(req.name().trim());
        t.setSpecialization(req.specialization().trim());
        t.setPhone(req.phone());
        return TrainerResponse.from(trainers.save(t));
    }

    @Transactional(readOnly = true)
    public List<TrainerResponse> findAll() {
        return trainers.findAll().stream().map(TrainerResponse::from).toList();
    }

    /** Deleting a trainer un-assigns their members first. */
    public void delete(Long id) {
        Trainer t = trainers.findById(id).orElseThrow(() -> new NotFoundException("Trainer not found: " + id));
        for (Member m : members.findByTrainerId(id)) {
            m.setTrainer(null);
        }
        trainers.delete(t);
    }
}
