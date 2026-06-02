package com.modart00.barber_system.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CustomerRequest {
    @NotBlank(message = "isim boş bırakılamaz.")
    private String name;

    @Email(message = "girilen metin email formatında olmalıdır.")
    private String email;

    private String phoneNumber;

}
