
package com.ousl.cloudlab.student.management;

import com.ousl.cloudlab.student.management.entity.Student;
import com.ousl.cloudlab.student.management.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentManagementApplicationTests {

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
    }

    @Test
    void contextLoads() {
        assertNotNull(studentRepository);
    }

    @Test
    void shouldCreateStudent() {
        Student student = new Student();
        student.setName("Test Student");
        student.setEmail("test@example.com");
        student.setCourse("Software Engineering");

        Student savedStudent = studentRepository.save(student);

        assertNotNull(savedStudent.getId());
        assertEquals("Test Student", savedStudent.getName());
    }

    @Test
    void shouldRetrieveStudent() {
        Student student = new Student();
        student.setName("Test Student");
        student.setEmail("test@example.com");
        student.setCourse("Software Engineering");

        Student savedStudent = studentRepository.save(student);

        Optional<Student> foundStudent =
                studentRepository.findById(savedStudent.getId());

        assertTrue(foundStudent.isPresent());
        assertEquals("test@example.com", foundStudent.get().getEmail());
    }

    @Test
    void shouldUpdateStudent() {
        Student student = new Student();
        student.setName("Original Name");
        student.setEmail("original@example.com");
        student.setCourse("Software Engineering");

        Student savedStudent = studentRepository.save(student);

        savedStudent.setName("Updated Name");
        studentRepository.save(savedStudent);

        Student updatedStudent =
                studentRepository.findById(savedStudent.getId()).orElseThrow();

        assertEquals("Updated Name", updatedStudent.getName());
    }

    @Test
    void shouldDeleteStudent() {
        Student student = new Student();
        student.setName("Test Student");
        student.setEmail("test@example.com");
        student.setCourse("Software Engineering");

        Student savedStudent = studentRepository.save(student);

        studentRepository.deleteById(savedStudent.getId());

        assertFalse(studentRepository.existsById(savedStudent.getId()));
    }
}
