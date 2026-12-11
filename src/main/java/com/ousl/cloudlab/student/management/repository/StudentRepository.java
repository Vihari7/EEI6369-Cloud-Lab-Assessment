package com.ousl.cloudlab.student.management.repository;

import com.ousl.cloudlab.student.management.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}