package com.ven.jsp.security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.ven.jsp.entity.Student;
import com.ven.jsp.entity.Teacher;
import com.ven.jsp.repository.StudentRepository;
import com.ven.jsp.repository.TeacherRepository;

@Component
public class UserDetailsServiceImpl implements UserDetailsService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Autowired
	private TeacherRepository teacherRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Student> std=studentRepository.findById(username);
		if(std.isPresent()) {
			return User.builder().username(std.get().getEmail()).password(std.get().getPassword()).authorities(std.get().getRole()).build();
		}
		Optional<Teacher> teacher = teacherRepository.findById(username);
		if(teacher.isPresent()) {
			return User.builder().username(teacher.get().getEmail()).password(teacher.get().getPassword()).authorities(teacher.get().getRole()).build();
		}
		throw new RuntimeException("No User Found on given details");
	}

}
