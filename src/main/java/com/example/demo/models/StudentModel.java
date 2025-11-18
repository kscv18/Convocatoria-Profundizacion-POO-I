package com.example.demo.models;

import java.time.LocalDate;
import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;

// Code First
@Entity
@Table(name="student")
public class StudentModel {
	
//	Fields
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Schema(description = "ID del estudiante asignado por la base de datos", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Column(length = 15, nullable = false, unique = true)
    @Schema(description = "Código único del estudiante", example = "STU12345", required = true)
    private String studentCode;

    @Column(length = 50, nullable = false)
    @Schema(description = "Nombre del estudiante", example = "Juan", required = true)
    private String firstName;

    @Column(length = 50, nullable = false)
    @Schema(description = "Apellido del estudiante", example = "Pérez", required = true)
    private String lastName;

    @Column(nullable = false)
    @Schema(description = "Fecha de nacimiento del estudiante", example = "2000-05-15", required = true)
    private LocalDate birthDate;

    @Column(length = 20, nullable = false, unique = true)
    @Schema(description = "Número de documento del estudiante", example = "1234567890", required = true)
    private String documentNumber;

    @Column(length = 40, nullable = false)
    @Schema(description = "Carrera del estudiante", example = "Ingeniería de Sistemas", required = true)
    private String major;

    @Column(length = 5)
    @Schema(description = "Tipo de sangre del estudiante", example = "O+", required = false)
    private String bloodType;

    @Column(length = 100, nullable = false, unique = true)
    @Schema(description = "Correo electrónico del estudiante", example = "juan.perez@email.com", required = true)
    private String email;

    @Column(length = 15, nullable = true)
    @Schema(description = "Número de teléfono del estudiante", example = "+573001234567", required = false)
    private String phoneNumber;

    @Column(nullable = false)
    @Schema(description = "Semestre actual del estudiante", example = "5", required = true)
    private int semester;

    @Column(nullable = false)
    @Schema(description = "Año de ingreso del estudiante", example = "2022", required = true)
    private int enrollmentYear;
    
//  Accessor Methods 

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getStudentCode() {
		return studentCode;
	}

	public void setStudentCode(String studentCode) {
		this.studentCode = studentCode;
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

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public String getDocumentNumber() {
		return documentNumber;
	}

	public void setDocumentNumber(String documentNumber) {
		this.documentNumber = documentNumber;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public String getBloodType() {
		return bloodType;
	}

	public void setBloodType(String bloodType) {
		this.bloodType = bloodType;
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

	public int getSemester() {
		return semester;
	}

	public void setSemester(int semester) {
		this.semester = semester;
	}

	public int getEnrollmentYear() {
		return enrollmentYear;
	}

	public void setEnrollmentYear(int enrollmentYear) {
		this.enrollmentYear = enrollmentYear;
	}
	
}
