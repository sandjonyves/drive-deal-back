// ClientRequestDTO.java
package com.example.drive_deal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClientRequestDTO {
    @NotBlank(message = "Name is mandatory")
    private String name;
    
    @Email(message = "Email should be valid")
    private String email;
    
    private String phone;
    private String address;
    
    // Pour les particuliers
    private String firstName;
    private String lastName;
    private String nationality;
    
    // Pour les sociétés
    private String companyId;
    private String vatNumber;
    
    @NotBlank(message = "Client type is mandatory")
    private String clientType; // "INDIVIDUAL" ou "COMPANY"
    
    private Long parentCompanyId; // Pour les filiales
}