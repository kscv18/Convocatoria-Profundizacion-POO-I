package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.ProfessorModel;
import com.example.demo.models.ResponseModel.ResponseModel;
import com.example.demo.repositories.ProfessorRepository;

@Service
public class ProfessorService {
    
    @Autowired
    ProfessorRepository professorRepository;
    
//  Retorna lista de docentes
    public List<ProfessorModel> getAll(){
    	
        return (List<ProfessorModel>) professorRepository.findAll();
        
    }
    
//  Crea un docente
    public ResponseModel save(ProfessorModel professor) {
		
		if (professorRepository.existsByProfessorCode(professor.getProfessorCode())) {
	        return new ResponseModel(false, "Ya existe un docente con el código: " + professor.getProfessorCode());
	    }

	    if (professorRepository.existsByDocumentNumber(professor.getDocumentNumber())) {
	        return new ResponseModel(false, "Ya existe un docente con el documento: " + professor.getDocumentNumber());
	    }

	    if (professorRepository.existsByEmail(professor.getEmail())) {
	        return new ResponseModel(false, "Ya existe un estudiante con el email: " + professor.getEmail());
	    }
	    
	    try {
	    	professorRepository.save(professor);
	    	return new ResponseModel(true, "El docente fue registrado correctamente");
	    }
	    catch(Exception ex) {
	    	return new ResponseModel(false, "Error al registrar el docente " + ex.getMessage());
	    }
	    
    }
    
//    public ProfessorModel save(ProfessorModel professor) {
//    	
//        try {
//            return professorRepository.save(professor);
//        }
//        
//        catch(Exception ex) {
//            return null;
//        }
//        
//    }
    
//  Verifica si existe un docente
    private boolean professorExists(Long id) {
    	
        return professorRepository.findById(id).isEmpty() ? false : true;
        
    }
    
    // Actualiza docente
    public ResponseModel update(ProfessorModel professor) {
    	
//		Verificar existencia
		if(!professorExists(professor.getId())) {
			
			return new ResponseModel(false, "El docente con ID " + professor.getId() + " no existe");
		}
		
		ProfessorModel actual = professorRepository.findById(professor.getId()).get();

	    List<String> cambios = new ArrayList<>();
	    
	 // ------------------ CAMPOS ÚNICOS ------------------

	    // studentCode (único)
	    if (!actual.getProfessorCode().equals(professor.getProfessorCode())) {
	        if (professorRepository.existsByProfessorCodeAndIdNot(professor.getProfessorCode(), professor.getId())) {
	            return new ResponseModel(false, "Ya existe un docente con el código: " + professor.getProfessorCode());
	        }
	        actual.setProfessorCode(professor.getProfessorCode());
	        cambios.add("código del docente");
	    }

	    // documentNumber (único)
	    if (!actual.getDocumentNumber().equals(professor.getDocumentNumber())) {
	        if (professorRepository.existsByDocumentNumberAndIdNot(professor.getDocumentNumber(), professor.getId())) {
	            return new ResponseModel(false, "Ya existe un docente con el documento: " + professor.getDocumentNumber());
	        }
	        actual.setDocumentNumber(professor.getDocumentNumber());
	        cambios.add("número de documento");
	    }

	    // email (único)
	    if (!actual.getEmail().equals(professor.getEmail())) {
	        if (professorRepository.existsByEmailAndIdNot(professor.getEmail(), professor.getId())) {
	            return new ResponseModel(false, "Ya existe un docente con el email: " + professor.getEmail());
	        }
	        actual.setEmail(professor.getEmail());
	        cambios.add("email");
	    }
    	
	 // ------------------ CAMPOS NO ÚNICOS ------------------

	    if (!actual.getDocumentType().equals(professor.getDocumentType())) {
	        actual.setDocumentType(professor.getDocumentType());
	        cambios.add("tipo de documento");
	    }

	    if (!actual.getFirstName().equals(professor.getFirstName())) {
	        actual.setFirstName(professor.getFirstName());
	        cambios.add("nombre");
	    }

	    if (!actual.getLastName().equals(professor.getLastName())) {
	        actual.setLastName(professor.getLastName());
	        cambios.add("apellido");
	    }

	    if (!Objects.equals(actual.getPhoneNumber(), professor.getPhoneNumber())) {
	        actual.setPhoneNumber(professor.getPhoneNumber());
	        cambios.add("teléfono");
	    }

	    if (!actual.getDepartment().equals(professor.getDepartment())) {
	        actual.setDepartment(professor.getDepartment());
	        cambios.add("departamento");
	    }

	    // ------------------ RESPUESTAS ------------------

	    if (cambios.isEmpty()) {
	        return new ResponseModel(false, "No se realizó ninguna actualización.");
	    }

	    if (cambios.size() == 8) { // todos los campos no únicos modificados
	        professorRepository.save(actual);
	        return new ResponseModel(true, "La información del docente fue actualizada completamente.");
	    }

	    // algunos campos cambiaron
	    professorRepository.save(actual);

	    return new ResponseModel(true, "Se actualizaron los siguientes campos: " + String.join(", ", cambios));

	    
    }
    
//    public ProfessorModel update(ProfessorModel professor) {
//    	
//        return professorExists(professor.getId()) ? professorRepository.save(professor) : null;
//        
//    }
    
    // Elimina docente
    public ResponseModel delete(Long id) {
    	
        try {
            if(professorExists(id)) {
                professorRepository.deleteById(id);
                return new ResponseModel(true, "El docente fue eliminado");
            }
            else {
                return new ResponseModel(false, "El docente no existe");
            }
        }
        
        catch(Exception ex) {
            System.out.print(ex.getMessage());
            return new ResponseModel(false, ex.getMessage());
        }
        
    }
}

