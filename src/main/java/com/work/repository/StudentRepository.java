package com.work.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.work.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
	
}
