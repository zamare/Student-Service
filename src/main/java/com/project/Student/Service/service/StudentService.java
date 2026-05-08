package com.project.Student.Service.service;
import com.project.Student.Service.dto.StudentDTO;
import com.project.Student.Service.model.Student;
import com.project.Student.Service.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student create(StudentDTO dto) {

        repo.findByEmail(dto.getEmail()).ifPresent(s -> {
            throw new RuntimeException("Email exists");
        });

        Student s = new Student();
        s.setFirstName(dto.getFirstName());
        s.setLastName(dto.getLastName());
        s.setEmail(dto.getEmail());
        s.setDateOfBirth(dto.getDateOfBirth());

        return repo.save(s);
    }

    public Student getByEmail(String email) {
        return repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public Student update(Long id, StudentDTO dto) {
        Student s = getById(id);

        s.setFirstName(dto.getFirstName());
        s.setLastName(dto.getLastName());
        s.setEmail(dto.getEmail());
        s.setDateOfBirth(dto.getDateOfBirth());

        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Student> getOlderThan(LocalDate date) {
        return repo.findOlderThan(date);
    }
}