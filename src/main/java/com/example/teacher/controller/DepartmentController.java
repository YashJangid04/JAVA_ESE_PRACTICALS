package com.example.teacher.controller;

import com.example.teacher.model.Department;
import com.example.teacher.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Department create(@RequestBody Department department) {
        return service.save(department);
    }

    // READ
    @GetMapping
    public List<Department> getAll() {
        return service.getAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department department) {
        return service.update(id, department);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Department deleted successfully";
    }
}
