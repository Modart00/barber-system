package com.modart00.barber_system.service;

import com.modart00.barber_system.dto.request.OperationRequest;
import com.modart00.barber_system.dto.response.OperationResponse;
import com.modart00.barber_system.entity.Operation;
import com.modart00.barber_system.repository.OperationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperationService {

    private final OperationRepository operationRepository;

    public OperationService(OperationRepository operationRepository) {
        this.operationRepository = operationRepository;
    }

    public OperationResponse addOperation(OperationRequest request) {

        Operation operation = new Operation();

        operation.setName(request.getName());
        operation.setCost(request.getCost());

        Operation savedOperation =
                operationRepository.save(operation);

        return new OperationResponse(
                savedOperation.getId(),
                savedOperation.getName(),
                savedOperation.getCost()
        );
    }

    public List<Operation> getAllOperations() {
        return operationRepository.findAll();
    }

    public Operation findById(Long id) {
        return operationRepository.findById(id)
                .orElse(null);
    }

    public void deleteById(Long id) {
        operationRepository.deleteById(id);
    }
}
