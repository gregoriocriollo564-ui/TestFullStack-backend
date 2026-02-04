package com.example.persona.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PersonaRequestDto {

    @NotBlank
    private String nombre;
    @NotBlank
    @Email
    private String email;

}
