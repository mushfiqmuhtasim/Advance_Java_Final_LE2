package org.example.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.example.dto.request.RegistrationRequest;
import org.example.dto.response.RegistrationResponse;
import org.example.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Validated
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    @GetMapping
    public List<RegistrationResponse> findAll(
            @RequestParam(required = false) @Positive(message = "studentId must be a positive number") Long studentId,
            @RequestParam(required = false) @Positive(message = "courseId must be a positive number") Long courseId) {
        return registrationService.findAll(studentId, courseId);
    }

    @GetMapping("/{id}")
    public RegistrationResponse findById(@PathVariable @Positive(message = "id must be a positive number") Long id) {
        return registrationService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegistrationResponse create(@Valid @RequestBody RegistrationRequest request) {
        return registrationService.create(request);
    }

    @PutMapping("/{id}")
    public RegistrationResponse update(@PathVariable @Positive(message = "id must be a positive number") Long id,
                                    @Valid @RequestBody RegistrationRequest request) {
        return registrationService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable @Positive(message = "id must be a positive number") Long id) {
        registrationService.delete(id);
    }
}
