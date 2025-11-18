package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.StudentModel;
import com.example.demo.models.ResponseModel.ResponseModel;
import com.example.demo.repositories.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	StudentRepository studentRepository;
	
//	Retorna lista de estudiantes
	public List<StudentModel> getAll(){
		
		return (List<StudentModel>)studentRepository.findAll();
		
	}
	
//	Crea un estudiante
	
	public ResponseModel save(StudentModel student) {
		
		if (studentRepository.existsByStudentCode(student.getStudentCode())) {
	        return new ResponseModel(false, "Ya existe un estudiante con el código: " + student.getStudentCode());
	    }

	    if (studentRepository.existsByDocumentNumber(student.getDocumentNumber())) {
	        return new ResponseModel(false, "Ya existe un estudiante con el documento: " + student.getDocumentNumber());
	    }

	    if (studentRepository.existsByEmail(student.getEmail())) {
	        return new ResponseModel(false, "Ya existe un estudiante con el email: " + student.getEmail());
	    }
	    
	    try {
	    	studentRepository.save(student);
	    	return new ResponseModel(true, "El estudiante fue registrado correctamente");
	    }
	    catch(Exception ex) {
	    	return new ResponseModel(false, "Error al registrar el estudiante " + ex.getMessage());
	    }
	    
	}
//	public StudentModel save(StudentModel student) {
//		
//		try {
//			return studentRepository.save(student);
//		}
//		
//		catch(Exception ex) {
//			return null;
//		}
//		
//	}
	
//	Verifica si existe un estudiante
	private boolean studentExists(Long id) {
		
		return studentRepository.existsById(id);
		
	}
	
//	Actualiza estudiante
	public ResponseModel update(StudentModel student) {
		
//		Verificar existencia
		if(!studentExists(student.getId())) {
			
			return new ResponseModel(false, "El estudiante con ID " + student.getId() + " no existe");
		}
		
		StudentModel actual = studentRepository.findById(student.getId()).get();

	    List<String> cambios = new ArrayList<>();


	    // ------------------ CAMPOS ÚNICOS ------------------

	    // studentCode (único)
	    if (!actual.getStudentCode().equals(student.getStudentCode())) {
	        if (studentRepository.existsByStudentCodeAndIdNot(student.getStudentCode(), student.getId())) {
	            return new ResponseModel(false, "Ya existe un estudiante con el código: " + student.getStudentCode());
	        }
	        actual.setStudentCode(student.getStudentCode());
	        cambios.add("código estudiantil");
	    }

	    // documentNumber (único)
	    if (!actual.getDocumentNumber().equals(student.getDocumentNumber())) {
	        if (studentRepository.existsByDocumentNumberAndIdNot(student.getDocumentNumber(), student.getId())) {
	            return new ResponseModel(false, "Ya existe un estudiante con el documento: " + student.getDocumentNumber());
	        }
	        actual.setDocumentNumber(student.getDocumentNumber());
	        cambios.add("número de documento");
	    }

	    // email (único)
	    if (!actual.getEmail().equals(student.getEmail())) {
	        if (studentRepository.existsByEmailAndIdNot(student.getEmail(), student.getId())) {
	            return new ResponseModel(false, "Ya existe un estudiante con el email: " + student.getEmail());
	        }
	        actual.setEmail(student.getEmail());
	        cambios.add("email");
	    }


	    // ------------------ CAMPOS NO ÚNICOS ------------------

	    if (!actual.getFirstName().equals(student.getFirstName())) {
	        actual.setFirstName(student.getFirstName());
	        cambios.add("nombre");
	    }

	    if (!actual.getLastName().equals(student.getLastName())) {
	        actual.setLastName(student.getLastName());
	        cambios.add("apellido");
	    }

	    if (!actual.getBirthDate().equals(student.getBirthDate())) {
	        actual.setBirthDate(student.getBirthDate());
	        cambios.add("fecha de nacimiento");
	    }

	    if (!actual.getMajor().equals(student.getMajor())) {
	        actual.setMajor(student.getMajor());
	        cambios.add("carrera");
	    }

	    if (!Objects.equals(actual.getBloodType(), student.getBloodType())) {
	        actual.setBloodType(student.getBloodType());
	        cambios.add("tipo de sangre");
	    }

	    if (!Objects.equals(actual.getPhoneNumber(), student.getPhoneNumber())) {
	        actual.setPhoneNumber(student.getPhoneNumber());
	        cambios.add("número de teléfono");
	    }

	    if (actual.getSemester() != student.getSemester()) {
	        actual.setSemester(student.getSemester());
	        cambios.add("semestre");
	    }

	    if (actual.getEnrollmentYear() != student.getEnrollmentYear()) {
	        actual.setEnrollmentYear(student.getEnrollmentYear());
	        cambios.add("año de ingreso");
	    }


	    // ------------------ RESPUESTAS ------------------

	    if (cambios.isEmpty()) {
	        return new ResponseModel(false, "No se realizó ninguna actualización.");
	    }

	    if (cambios.size() == 11) { // todos los campos modificados
	        studentRepository.save(actual);
	        return new ResponseModel(true, "La información del estudiante fue actualizada completamente.");
	    }

	    // algunos campos cambiaron
	    studentRepository.save(actual);

	    return new ResponseModel(true, "Se actualizaron los siguientes campos: " + String.join(", ", cambios));
		
	}
//	public StudentModel update(StudentModel student) {
//		
//		return studentExists(student.getId()) ? studentRepository.save(student) : null;
//		
//	}
//	
//	Elimina estudiante
	public ResponseModel delete(Long Id) {
		
		try {
			if(studentExists(Id)) {
				studentRepository.deleteById(Id);
				return new ResponseModel(true, "El estudiante fue eliminado");
			}
			else {
				return new ResponseModel(false, "El estudiante no existe");
			}
		}
		
		catch(Exception ex) {
			System.out.print(ex.getMessage());
			return new ResponseModel(false, "Error al eliminar el estudiante " + ex.getMessage());
		}
		
	}

}
