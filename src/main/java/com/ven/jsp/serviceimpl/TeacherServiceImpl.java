package com.ven.jsp.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ven.jsp.dto.TeacherDto;
import com.ven.jsp.entity.Teacher;
import com.ven.jsp.exception.NoTeacherFoundException;
import com.ven.jsp.repository.TeacherRepository;
import com.ven.jsp.service.TeacherService;

@Service
public class TeacherServiceImpl implements TeacherService {

	@Autowired
	private TeacherRepository teacherRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Override
	public ResponseEntity<?> getAllTeacherService() {
		List<Teacher> teacher = teacherRepository.findAll();
		if (teacher.size() >= 0) {
			List<TeacherDto> res = new ArrayList<>();
			for (int i = 0; i < teacher.size(); i++) {
				TeacherDto dto = new TeacherDto();
				dto.setDepartment(teacher.get(i).getDepartment());
				dto.setFirstName(teacher.get(i).getFirstName());
				dto.setLastName(teacher.get(i).getLastName());
				res.add(dto);
			}
			return ResponseEntity.status(HttpStatus.OK).body(res);
		}
		throw new NoTeacherFoundException("No Teacher found on given details");
	}

	@Override
	public ResponseEntity<?> getTeacherByIdService(String email) {
		Optional<Teacher> teacher = teacherRepository.findById(email);
		if (teacher.isPresent()) {
			TeacherDto teach = new TeacherDto();
			teach.setDepartment(teacher.get().getDepartment());
			teach.setFirstName(teacher.get().getFirstName());
			teach.setLastName(teacher.get().getLastName());
			return ResponseEntity.ok(teach);
		}
		throw new NoTeacherFoundException("No Teacher Found by given details");
	}

	@Override
	public ResponseEntity<?> saveTeacherService(Teacher teacher) {
		teacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
		Teacher teach = teacherRepository.save(teacher);
		return ResponseEntity.status(HttpStatus.OK).body(teach);
	}

	@Override
	public ResponseEntity<?> updateTeacherService(Teacher teacher) {
		Optional<Teacher> findTeach = teacherRepository.findById(teacher.getEmail());
		if (findTeach.isPresent()) {
			teacher.setPassword(passwordEncoder.encode(teacher.getPassword()));
			Teacher teach = teacherRepository.save(teacher);
			return ResponseEntity.status(HttpStatus.OK).body(teach);
		}
		throw new NoTeacherFoundException("No Teacher Found by given details");
	}

	@Override
	public ResponseEntity<?> deleteTeacherService(String email) {
		Optional<Teacher> teacher=teacherRepository.findById(email);
		if(teacher.isPresent()) {
			teacherRepository.deleteById(email);
			return ResponseEntity.status(HttpStatus.OK).body("Teacher Had Deleted");
		}		
		throw new NoTeacherFoundException("No Teacher found on given details");
	}

}
