package com.ven.jsp.service;

import org.springframework.http.ResponseEntity;

import com.ven.jsp.dto.StudentDto;
import com.ven.jsp.entity.Login;
import com.ven.jsp.entity.Teacher;

public interface TeacherStudentService {

	ResponseEntity<?> assignTeacherService(String teacherEmail, String studentEmail);

	ResponseEntity<?> assignStudentService(String studentEmail, String teacherEmail);

	ResponseEntity<?> findStudentGetsTeacherService(String studentEmail);

	ResponseEntity<?> teacherGetsStudentService(String email);

	ResponseEntity<?> getAllAdminStudentDetailsService();

	ResponseEntity<?> getAllAdminTeacherDetailsService();

	ResponseEntity<?> loginService(Login login);

}
