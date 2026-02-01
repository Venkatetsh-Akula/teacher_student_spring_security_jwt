package com.ven.jsp.entity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ven.jsp.entity.Login;
import com.ven.jsp.service.TeacherStudentService;


@RestController
@RequestMapping("/teacherstudent")
public class TeacherStudentController {
	
	@Autowired
	private TeacherStudentService teacherStudentService;
	
	@PostMapping("/assignteacher")
	public ResponseEntity<?> assignTeacher(@RequestParam String teacherEmail,@RequestParam String studentEmail) {
		return teacherStudentService.assignTeacherService(teacherEmail,studentEmail);
	}
	
	@PostMapping("/assignstudent")
	public ResponseEntity<?> assignStudent(@RequestParam String studentEmail,@RequestParam String teacherEmail){
		return teacherStudentService.assignStudentService(studentEmail,teacherEmail);
	}
	
	
	@GetMapping("/studentgetsteacher")
	public ResponseEntity<?> studentGetsTeacher(@RequestParam String studentEmail){
		return teacherStudentService.findStudentGetsTeacherService(studentEmail);
	}
	
	@GetMapping("/teachergetsstudent")
	public ResponseEntity<?> teacherGetsStudent(@RequestParam String email){
		return teacherStudentService.teacherGetsStudentService(email);
	}
	
	@GetMapping("/adminstudentdetails")
	public ResponseEntity<?> getAllAdminStduentsDetails(){
		return teacherStudentService.getAllAdminStudentDetailsService();
	}
	
	@GetMapping("/adminteacherdetails")
	public ResponseEntity<?> getAllTeacherAdminDetails(){
		return teacherStudentService.getAllAdminTeacherDetailsService();
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Login login){
		return teacherStudentService.loginService(login);
	}

}
