package com.ven.jsp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ven.jsp.entity.Teacher;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, String>{

}
