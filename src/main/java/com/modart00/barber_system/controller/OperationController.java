package com.modart00.barber_system.controller;

import com.modart00.barber_system.dto.request.OperationRequest;
import com.modart00.barber_system.dto.response.OperationResponse;
import com.modart00.barber_system.entity.Operation;
import com.modart00.barber_system.service.OperationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/operations")
public class OperationController {

    private final OperationService operationService;

    public OperationController(OperationService operationService) {
        this.operationService = operationService;
    }

    @PostMapping
    public OperationResponse addOperation(@Valid @RequestBody OperationRequest request) {
        return operationService.addOperation(request);
    }

    @GetMapping
    public List<Operation> getAllOperations() {
        return operationService.getAllOperations();
    }

    @GetMapping("/{id}")
    public Operation findById(@PathVariable Long id) {
        return operationService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        operationService.deleteById(id);
    }
}