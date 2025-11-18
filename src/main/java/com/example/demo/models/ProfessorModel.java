package com.example.demo.models;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name="professor")
public class ProfessorModel {
	
//	Fields
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID del docente asignado por la base de datos", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(length = 15, nullable = false, unique = true)
    @Schema(description = "Código único del docente", example = "PROF12345", required = true)
    private String professorCode;

    @Column(length = 20, nullable = false)
    @Schema(description = "Tipo de documento del docente", example = "C.C.", required = true)
    private String documentType;

    @Column(length = 20, nullable = false, unique = true)
    @Schema(description = "Número de documento del docente", example = "1234567890", required = true)
    private String documentNumber;

    @Column(length = 50, nullable = false)
    @Schema(description = "Nombres del docente", example = "María", required = true)
    private String firstName;

    @Column(length = 50, nullable = false)
    @Schema(description = "Apellidos del docente", example = "Gómez", required = true)
    private String lastName;

    @Column(length = 100, nullable = false, unique = true)
    @Schema(description = "Correo electrónico del docente", example = "maria.gomez@email.com", required = true)
    private String email;

    @Column(length = 15)
    @Schema(description = "Número de teléfono del docente", example = "+573001234567", required = false)
    private String phoneNumber;

    @Column(length = 40)
    @Schema(description = "Área o departamento académico al que pertenece el docente", example = "Ingeniería de Sistemas", required = false)
    private String department;
	
//	Accessor Methods

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProfessorCode() {
		return professorCode;
	}

	public void setProfessorCode(String professorCode) {
		this.professorCode = professorCode;
	}

	public String getDocumentType() {
		return documentType;
	}

	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}

	public String getDocumentNumber() {
		return documentNumber;
	}

	public void setDocumentNumber(String documentNumber) {
		this.documentNumber = documentNumber;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}
	
}
