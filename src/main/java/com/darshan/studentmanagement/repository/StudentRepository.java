package com.darshan.studentmanagement.repository;

import com.darshan.studentmanagement.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
