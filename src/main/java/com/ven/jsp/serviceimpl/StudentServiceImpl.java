package com.ven.jsp.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ven.jsp.dto.StudentDto;
import com.ven.jsp.entity.Student;
import com.ven.jsp.exception.NoStudentFoundException;
import com.ven.jsp.repository.StudentRepository;
import com.ven.jsp.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public ResponseEntity<?> getAllStudentService() {
		List<Student> std = studentRepository.findAll();
		if (std.size() <= 0) {
			throw new NoStudentFoundException("No student found");
		}
		List<StudentDto> res = new ArrayList<>();
		for (int i = 0; i < std.size(); i++) {
			StudentDto dto = new StudentDto();
			dto.setBranch(std.get(i).getBranch());
			dto.setCgpa(std.get(i).getCgpa());
			dto.setFirstName(std.get(i).getFirstName());
			dto.setLastName(std.get(i).getLastName());
			dto.setRollNumber(std.get(i).getRollNumber());
			res.add(dto);
		}
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}

	@Override
	public ResponseEntity<?> getStudentServiceById(String email) {
		Optional<Student> std = studentRepository.findById(email);
		if (std.isPresent()) {
			StudentDto res = new StudentDto();
			res.setBranch(std.get().getBranch());
			res.setCgpa(std.get().getCgpa());
			res.setFirstName(std.get().getFirstName());
			res.setLastName(std.get().getLastName());
			res.setRollNumber(std.get().getRollNumber());
			return ResponseEntity.status(HttpStatus.OK).body(res);
		} else {
			throw new NoStudentFoundException("No Studnet Found on given id");
		}
	}

	@Override
	public ResponseEntity<?> saveStudentService(Student student) {
		student.setPassword(passwordEncoder.encode(student.getPassword()));
		Student std = studentRepository.save(student);
		return ResponseEntity.status(HttpStatus.OK).body(std);
	}

	@Override
	public ResponseEntity<?> updateStudentService(Student student) {
		Optional<Student> std = studentRepository.findById(student.getEmail());
		if (std.isPresent()) {
			student.setPassword(passwordEncoder.encode(student.getPassword()));
			Student updatedStudent = studentRepository.save(student);
			return ResponseEntity.status(HttpStatus.OK).body(updatedStudent);
		}
		throw new NoStudentFoundException("No Studnet found on given details");
	}

	@Override
	public ResponseEntity<?> deleteStudentService(String email) {
		Optional<Student> std = studentRepository.findById(email);
		if (std.isPresent()) {
			studentRepository.deleteById(email);
			return ResponseEntity.status(HttpStatus.OK).body("Student Deleted");
		}
		throw new NoStudentFoundException("No Student Found on given id");
	}

}
