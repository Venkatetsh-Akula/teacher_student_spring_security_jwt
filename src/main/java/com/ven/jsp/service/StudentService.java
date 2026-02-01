package com.ven.jsp.service;

import org.springframework.http.ResponseEntity;

import com.ven.jsp.entity.Student;

public interface StudentService {

	ResponseEntity<?> getAllStudentService();

	ResponseEntity<?> getStudentServiceById(String email);

	ResponseEntity<?> saveStudentService(Student student);

	ResponseEntity<?> updateStudentService(Student student);

	ResponseEntity<?> deleteStudentService(String email);

}
