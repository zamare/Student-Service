package com.project.Student.Service.controller;
import com.project.Student.Service.dto.StudentDTO;
import com.project.Student.Service.model.Student;
import com.project.Student.Service.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student create(@Valid @RequestBody StudentDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,
                          @Valid @RequestBody StudentDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/search/email")
    public Student findByEmail(@RequestParam String value) {
        return service.getByEmail(value);
    }

    @GetMapping("/search/jpql/dob-before")
    public List<Student> older(@RequestParam String date) {
        return service.getOlderThan(LocalDate.parse(date));
    }
}
