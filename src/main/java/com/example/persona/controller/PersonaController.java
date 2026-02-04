package com.example.persona.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.persona.dto.PersonaRequestDto;
import com.example.persona.dto.PersonaResponseDto;
import com.example.persona.service.PersonaService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("api/v1/personas")
@AllArgsConstructor
public class PersonaController {

    private final PersonaService personaService;

    @GetMapping
    public ResponseEntity<List<PersonaResponseDto>> getAllPersonas(){
        return ResponseEntity.ok(personaService.getAll());
    }

    @PostMapping
    public ResponseEntity<PersonaResponseDto> savePersona(@Valid @RequestBody PersonaRequestDto request){
        PersonaResponseDto response = personaService.savePersona(request);
        return ResponseEntity.ok(response);
    }

}
