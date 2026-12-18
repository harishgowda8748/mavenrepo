package com.gym.controller;

import com.gym.dto.MemberRequest;
import com.gym.dto.MemberResponse;
import com.gym.dto.RenewRequest;
import com.gym.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse create(@Valid @RequestBody MemberRequest req) {
        return service.create(req);
    }

    @GetMapping
    public List<MemberResponse> list() {
        return service.findAll();
    }

    @GetMapping("/expiring")
    public List<MemberResponse> expiring(@RequestParam(defaultValue = "7") int days) {
        return service.findExpiring(days);
    }

    @GetMapping("/{id}")
    public MemberResponse get(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping("/{id}/renew")
    public MemberResponse renew(@PathVariable Long id, @Valid @RequestBody RenewRequest req) {
        return service.renew(id, req.plan());
    }

    @PutMapping("/{id}/trainer/{trainerId}")
    public MemberResponse assignTrainer(@PathVariable Long id, @PathVariable Long trainerId) {
        return service.assignTrainer(id, trainerId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
