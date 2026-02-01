package com.ven.jsp.service;

import org.springframework.http.ResponseEntity;

import com.ven.jsp.entity.Teacher;

public interface TeacherService {

	ResponseEntity<?> getAllTeacherService();

	ResponseEntity<?> getTeacherByIdService(String email);

	ResponseEntity<?> saveTeacherService(Teacher teacher);

	ResponseEntity<?> updateTeacherService(Teacher teacher);

	ResponseEntity<?> deleteTeacherService(String email);

}
