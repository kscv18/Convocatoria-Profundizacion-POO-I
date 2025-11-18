package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.ProfessorModel;
import com.example.demo.services.ProfessorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

@Tag(name = "Professor Controller", description = "Gestión de docentes")
@RestController
@RequestMapping("/professor")
public class ProfessorController {
    
    @Autowired
    private ProfessorService professorService;
    
    @GetMapping
    @Operation(summary = "Obtener los docentes", description = "Devuelve la lista completa de los docentes registrados")
    public ResponseEntity<List<ProfessorModel>> getAll(){
    	
        return ResponseEntity.ok(professorService.getAll());
        
    }
    
    @PostMapping
    @Operation(summary = "Crear un docente", description = "Registra un nuevo docente con todos sus datos")
    public ResponseEntity<?> save(
    		@RequestBody(description = "Datos del docente a registrar", required = true)
            @org.springframework.web.bind.annotation.RequestBody ProfessorModel professorModel){
    	
        return ResponseEntity.ok(professorService.save(professorModel));
        
    }
    
    @PutMapping
    @Operation(summary = "Actualizar un docente", description = "Actualiza la información de un docente")
    public ResponseEntity<?> update(
    		@RequestBody(description = "Datos del docente a actualizar", required = true)
            @org.springframework.web.bind.annotation.RequestBody ProfessorModel professorModel){
    	
        return ResponseEntity.ok(professorService.update(professorModel));
        
    }
    
    @DeleteMapping("/{Id}")
    @Operation(summary = "Eliminar un docente", description = "Elimina un docente por su ID")
    public ResponseEntity<?> delete(
    		@Parameter(description = "ID del docente que se va a eliminar", example = "1")
    		@PathVariable("Id") Long id){
    	
        return ResponseEntity.ok(professorService.delete(id));
        
    }
    
}