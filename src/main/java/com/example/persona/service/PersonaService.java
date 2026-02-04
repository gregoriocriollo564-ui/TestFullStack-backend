package com.example.persona.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.persona.dto.PersonaRequestDto;
import com.example.persona.dto.PersonaResponseDto;
import com.example.persona.entity.Persona;
import com.example.persona.repository.PersonaRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PersonaService {

    private final PersonaRepository personaRepository;

    public List<PersonaResponseDto> getAll(){
        List<Persona> personas = personaRepository.findAll();
        List<PersonaResponseDto> responseDtos = new ArrayList<>();
        for(Persona persona : personas){
            responseDtos.add(convertTo(persona));

        }
        return responseDtos;
    }

    public PersonaResponseDto savePersona(PersonaRequestDto request){
        Persona persona = new Persona();
        persona.setNombre(request.getNombre());
        persona.setEmail(request.getEmail());
        Persona savedPersona = personaRepository.save(persona);
        return convertTo(savedPersona);

    }

    public PersonaResponseDto convertTo(Persona persona){
        PersonaResponseDto response = new PersonaResponseDto();
        response.setId(persona.getId());
        response.setNombre(persona.getNombre());
        response.setEmail(persona.getEmail());
        return response;
    }

}
