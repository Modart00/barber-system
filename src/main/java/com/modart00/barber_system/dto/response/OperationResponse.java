package com.modart00.barber_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OperationResponse {
    private Long id;
    private String name;
    private double cost;
}
