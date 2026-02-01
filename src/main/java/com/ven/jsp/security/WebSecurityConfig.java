package com.ven.jsp.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ven.jsp.jwt.JwtRequestFilter;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {
	
	@Autowired
	private JwtRequestFilter jwtRequestFilter;
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public UserDetailsServiceImpl student() {
		return new UserDetailsServiceImpl();
	}
		
	@Bean
	public SecurityFilterChain httpSecurity(HttpSecurity http) {
		http
		.csrf(csrf->csrf.disable())
		.cors(cors->cors.disable())
		.authorizeHttpRequests(req->
		req.requestMatchers("/teacherstudent/login","/student/test","/teacher/test").permitAll()
		.requestMatchers("/student/id","/student/updatestudent","/student/savestudent","/teacherstudent/studentgetsteacher").hasRole("STUDENT")
		.requestMatchers("/student/allstudent","/student/deletestudent","/teacher/id","/teacher/saveteacher","/teacher/updateteacher","/teacherstudent/teachergetsstudent").hasRole("TEACHER")
		.requestMatchers("/teacherstudent/assignteacher","/teacherstudent/assignstudent","/teacherstudent/adminstudentdetails","/teacherstudent/adminteacherdetails","/teacher/allteacher","/teacher/deleteteacher").hasRole("ADMIN")
		).httpBasic(Customizer.withDefaults())
		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();
	}

}
