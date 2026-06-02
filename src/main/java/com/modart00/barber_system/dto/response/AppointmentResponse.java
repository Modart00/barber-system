package com.modart00.barber_system.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class AppointmentResponse {

    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDate date;
    private String detail;

    private Long customerId;
    private String customerName;

    private Long employeeId;
    private String employeeName;

    private Long operationId;
    private String operationName;
    private double operationCost;
}