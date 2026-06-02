package com.modart00.barber_system.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;


@Data
public class AppointmentRequest {

    @JsonFormat(pattern = "dd.MM.yyyy")
    @NotNull(message = "tarih boş bırakılamaz.")
    private LocalDate date;

    @NotBlank(message = "detay boş bırakılamaz.")
    private String detail;

    @NotNull(message = "customerId boş bırakılamaz.")
    private Long customerId;

    @NotNull(message = "employeeId boş bırakılamaz.")
    private Long employeeId;

    @NotNull(message = "operationId boş bırakılamaz.")
    private Long operationId;
}