package com.example.teacher.service;

import com.example.teacher.model.Department;
import com.example.teacher.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public Department save(Department department) {
        return repo.save(department);
    }

    public List<Department> getAll() {
        return repo.findAll();
    }

    public Department update(Long id, Department updated) {
        Department department = repo.findById(id).orElseThrow();
        department.setName(updated.getName());
        department.setCode(updated.getCode());
        return repo.save(department);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
