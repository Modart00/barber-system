package com.modart00.barber_system.repository;

import com.modart00.barber_system.entity.Operation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationRepository extends JpaRepository<Operation,Long> {
}
