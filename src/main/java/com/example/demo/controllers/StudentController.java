package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.models.StudentModel;
import com.example.demo.services.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.parameters.RequestBody;


@Tag(name = "Student Controller", description = "Gestión de estudiantes")
@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping
	@Operation(summary = "Obtener los estudiantes", description = "Devuelve la lista completa de los estudiantes regsitrados")
	public ResponseEntity<List<StudentModel>> getAll(){
		
		return ResponseEntity.ok(studentService.getAll());
		
	}
	
	@PostMapping
	@Operation(summary = "Crear un estudiante", description = "Registra un nuevo estudiante con todos sus datos")
	public ResponseEntity<?> save(
	        @RequestBody(description = "Datos del estudiante a registrar", required = true)
	        @org.springframework.web.bind.annotation.RequestBody StudentModel studentModel) {
		
		return ResponseEntity.ok(studentService.save(studentModel));
		
	}
	
	@PutMapping
	@Operation(summary = "Actualizar un estudiante", description = "Actualiza la información de un estudiante")
	public ResponseEntity<?> update(
	        @RequestBody(description = "Datos del estudiante a actualizar", required = true)
	        @org.springframework.web.bind.annotation.RequestBody StudentModel studentModel) {
		
		return ResponseEntity.ok(studentService.update(studentModel));
		
	}
	
	@DeleteMapping("/{Id}")
	@Operation(summary = "Eliminar un estudiante", description = "Elimina un estudiante por su ID")
	public ResponseEntity<?> delete(
			@Parameter(description = "ID del estudiante que se va a eliminar", example = "1")
			@PathVariable("Id") Long id){
		
		return ResponseEntity.ok(studentService.delete(id));
		
	}
	
}