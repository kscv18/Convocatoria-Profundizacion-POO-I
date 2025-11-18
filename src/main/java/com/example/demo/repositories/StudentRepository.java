package com.example.demo.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.StudentModel;


@Repository
public interface StudentRepository extends CrudRepository <StudentModel, Long>{
	
	boolean existsByStudentCode(String studentCode);
	boolean existsByDocumentNumber(String documentNumber);
	boolean existsByEmail(String email);
	
	
	boolean existsByDocumentNumberAndIdNot(String documentNumber, Long id);
	boolean existsByEmailAndIdNot(String email, Long id);
	boolean existsByStudentCodeAndIdNot(String studentCode, Long id);
	
}
