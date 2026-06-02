package com.modart00.barber_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
@Data
public class EmployeeRequest {

    @NotBlank(message = "isim boş bırakılamaz.")
    private String name;

    @NotBlank(message = "uzmanlık alanı boş bırakılamaz.")
    private String specialty;

    @PositiveOrZero(message = "maaş 0'dan az olamaz")
    private double salary;

}
