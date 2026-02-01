package com.ven.jsp.entity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ven.jsp.entity.Student;
import com.ven.jsp.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	
	@GetMapping("/test")
	public ResponseEntity<?> studentTest(){
		return ResponseEntity.status(HttpStatus.OK).body("I am from Student");
	}
	
	@GetMapping("/allstudent")
	public ResponseEntity<?> getAllStudent(){
		return studentService.getAllStudentService();
	}
	
	@GetMapping("/id")
	public ResponseEntity<?> getStudentById(@RequestParam String email){
		return studentService.getStudentServiceById(email);
	}
	
	@PostMapping("/savestudent")
	public ResponseEntity<?> saveStudent(@RequestBody Student student){
		return studentService.saveStudentService(student);
	}
	
	@PutMapping("/updatestudent")
	public ResponseEntity<?> upadteStudent(@RequestBody Student student){
		return studentService.updateStudentService(student);
	}
	
	@DeleteMapping("/deletestudent")
	public ResponseEntity<?> deleteStudent(@RequestParam String email){
		return studentService.deleteStudentService(email);
	}
	
	

}
