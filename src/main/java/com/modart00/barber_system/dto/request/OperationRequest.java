package com.modart00.barber_system.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
@Data
public class OperationRequest {
    @NotBlank(message = "isim boş bırakılamaz.")
    private String name;

    @PositiveOrZero(message = "ücret 0'dan yüksek olmalıdır.")
    private double cost;


}
