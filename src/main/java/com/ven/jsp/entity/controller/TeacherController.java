package com.ven.jsp.entity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ven.jsp.entity.Teacher;
import com.ven.jsp.service.TeacherService;

@RestController
@RequestMapping("/teacher")
public class TeacherController {
	
	@Autowired
	private TeacherService teacherService;
	
	@GetMapping("/test")
	public String test(){
		return "I am from teach controller";
	}
	
	@GetMapping("/allteacher")
	public ResponseEntity<?> getAllTeacher(){
		return teacherService.getAllTeacherService();
	}
	
	@GetMapping("/id")
	public ResponseEntity<?> getTeacherById(@RequestParam String email){
		return teacherService.getTeacherByIdService(email);
	}
	
	@PostMapping("/saveteacher")
	public ResponseEntity<?> saveTeacher(@RequestBody Teacher teacher){
		return teacherService.saveTeacherService(teacher);
	}
	
	@PutMapping("/updateteacher")
	public ResponseEntity<?> updateTeacher(@RequestBody Teacher teacher){
		return teacherService.updateTeacherService(teacher);
	}
	
	@DeleteMapping("/deleteteacher")
	public ResponseEntity<?> deleteTeacher(@RequestParam String email){
		return teacherService.deleteTeacherService(email);
	}

}
