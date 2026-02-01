package com.ven.jsp.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.ven.jsp.dto.StudentDto;
import com.ven.jsp.dto.StudentGetsTeacherDto;
import com.ven.jsp.dto.TeacherDto;
import com.ven.jsp.dto.TeacherGetsStudent;
import com.ven.jsp.entity.Login;
import com.ven.jsp.entity.Student;
import com.ven.jsp.entity.Teacher;
import com.ven.jsp.exception.NoStudentFoundException;
import com.ven.jsp.exception.NoTeacherFoundException;
import com.ven.jsp.jwt.JwtUtil;
import com.ven.jsp.repository.StudentRepository;
import com.ven.jsp.repository.TeacherRepository;
import com.ven.jsp.security.UserDetailsServiceImpl;
import com.ven.jsp.service.TeacherStudentService;

@Service
public class TeacherStudentServiceImpl implements TeacherStudentService {

	@Autowired
	private StudentRepository studentRepository;
	@Autowired
	private TeacherRepository teacherRepository;
	@Autowired
	private UserDetailsServiceImpl userDetailsServiceImpl;
	@Autowired
	private JwtUtil jwtUtil;

	@Override
	public ResponseEntity<?> assignTeacherService(String teacherEmail, String studentEmail) {
		Optional<Student> student = studentRepository.findById(studentEmail);
		if (student.isPresent()) {
			Optional<Teacher> tech = teacherRepository.findById(teacherEmail);
			if (tech.isPresent()) {
				student.get().setTeacher(tech.get());
				Student std = studentRepository.save(student.get());
				TeacherDto teacherDto = new TeacherDto();
				teacherDto.setDepartment(std.getTeacher().getDepartment());
				teacherDto.setFirstName(std.getTeacher().getFirstName());
				teacherDto.setLastName(std.getTeacher().getLastName());
				StudentGetsTeacherDto studentGetsTeacherDto = new StudentGetsTeacherDto();
				studentGetsTeacherDto.setBranch(std.getBranch());
				studentGetsTeacherDto.setCgpa(std.getCgpa());
				studentGetsTeacherDto.setFirstName(std.getFirstName());
				studentGetsTeacherDto.setLastName(std.getLastName());
				studentGetsTeacherDto.setRollNumber(std.getRollNumber());
				studentGetsTeacherDto.setTeacher(teacherDto);
				return ResponseEntity.status(HttpStatus.OK).body(studentGetsTeacherDto);
			} else {
				throw new NoTeacherFoundException("No Teacher Found by Given details");
			}
		}
		throw new NoStudentFoundException("No Student found on given details");
	}

	@Override
	public ResponseEntity<?> assignStudentService(String studentEmail, String teacherEmail) {
		Optional<Teacher> teacher = teacherRepository.findById(teacherEmail);
		if (teacher.isPresent()) {
			Optional<Student> std = studentRepository.findById(studentEmail);
			if (std.isPresent()) {
				teacher.get().getStudent().add(std.get());
				teacher.get().setStudent(teacher.get().getStudent());
				Teacher tech = teacherRepository.save(teacher.get());
				List<StudentDto> dto = new ArrayList<>();
				for (int i = 0; i < tech.getStudent().size(); i++) {
					StudentDto studentDto = new StudentDto();
					studentDto.setBranch(tech.getStudent().get(i).getBranch());
					studentDto.setCgpa(tech.getStudent().get(i).getCgpa());
					studentDto.setFirstName(tech.getStudent().get(i).getFirstName());
					studentDto.setLastName(tech.getStudent().get(i).getLastName());
					studentDto.setRollNumber(tech.getStudent().get(i).getRollNumber());
					dto.add(studentDto);
				}
				TeacherGetsStudent teacherGetsStudent = new TeacherGetsStudent();
				teacherGetsStudent.setDepartment(tech.getDepartment());
				teacherGetsStudent.setFirstName(tech.getFirstName());
				teacherGetsStudent.setLastName(tech.getLastName());
				teacherGetsStudent.setStudent(dto);

				return ResponseEntity.status(HttpStatus.OK).body(teacherGetsStudent);
			} else {
				throw new NoStudentFoundException("No Student Found by given details");
			}
		}
		throw new NoTeacherFoundException("No Teacher found on given details");
	}

	@Override
	public ResponseEntity<?> findStudentGetsTeacherService(String studentEmail) {
		Optional<Student> student = studentRepository.findById(studentEmail);
		if (student.isEmpty()) {
			throw new NoStudentFoundException("No Student Found Exception");
		}
		StudentGetsTeacherDto res = new StudentGetsTeacherDto();
		res.setBranch(student.get().getBranch());
		res.setCgpa(student.get().getCgpa());
		res.setFirstName(student.get().getFirstName());
		res.setLastName(student.get().getLastName());
		res.setRollNumber(student.get().getRollNumber());
		TeacherDto teacherDto = new TeacherDto();
		teacherDto.setDepartment(student.get().getTeacher().getDepartment());
		teacherDto.setFirstName(student.get().getTeacher().getFirstName());
		teacherDto.setLastName(student.get().getTeacher().getLastName());
		res.setTeacher(teacherDto);
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}

	@Override
	public ResponseEntity<?> teacherGetsStudentService(String email) {
		Optional<Teacher> teacher = teacherRepository.findById(email);
		if (teacher.isEmpty()) {
			throw new NoTeacherFoundException("No Teacher found on given details");
		}
		TeacherGetsStudent res = new TeacherGetsStudent();
		res.setDepartment(teacher.get().getDepartment());
		res.setFirstName(teacher.get().getFirstName());
		res.setLastName(teacher.get().getLastName());
		List<StudentDto> std = new ArrayList<>();
		for (int i = 0; i < teacher.get().getStudent().size(); i++) {
			StudentDto s = new StudentDto();
			Student fs = teacher.get().getStudent().get(i);
			s.setBranch(fs.getBranch());
			s.setCgpa(fs.getCgpa());
			s.setFirstName(fs.getFirstName());
			s.setLastName(fs.getLastName());
			s.setRollNumber(fs.getRollNumber());
			std.add(s);
		}
		res.setStudent(std);
		return ResponseEntity.status(HttpStatus.OK).body(res);
	}

	@Override
	public ResponseEntity<?> getAllAdminStudentDetailsService() {
		List<Student> student = studentRepository.findAll();
		return ResponseEntity.status(HttpStatus.OK).body(student);
	}

	@Override
	public ResponseEntity<?> getAllAdminTeacherDetailsService() {
		List<Teacher> teacher = teacherRepository.findAll();
		return ResponseEntity.status(HttpStatus.OK).body(teacher);
	}

	@Override
	public ResponseEntity<?> loginService(Login login) {
		Optional<Student> std = studentRepository.findById(login.getEmail());
		if (std.isPresent()) {
			UserDetails user = userDetailsServiceImpl.loadUserByUsername(login.getEmail());
			String token = jwtUtil.generateToken(user);
			return ResponseEntity.status(HttpStatus.OK).body(token);
		}
		Optional<Teacher> teach = teacherRepository.findById(login.getEmail());
		if (teach.isPresent()) {
			UserDetails user = userDetailsServiceImpl.loadUserByUsername(teach.get().getEmail());
			String token = jwtUtil.generateToken(user);
			return ResponseEntity.status(HttpStatus.OK).body(token);
		}
		throw new RuntimeException("No User Found by given details");
	}

}
