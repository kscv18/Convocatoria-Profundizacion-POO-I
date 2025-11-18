package com.example.demo.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.ProfessorModel;

@Repository
public interface ProfessorRepository extends CrudRepository <ProfessorModel, Long>{
	
	boolean existsByProfessorCode(String professorCode);
	boolean existsByDocumentNumber(String documentNumber);
	boolean existsByEmail(String email);
	
	
	boolean existsByDocumentNumberAndIdNot(String documentNumber, Long id);
	boolean existsByEmailAndIdNot(String email, Long id);
	boolean existsByProfessorCodeAndIdNot(String professorCode, Long id);
	
}
