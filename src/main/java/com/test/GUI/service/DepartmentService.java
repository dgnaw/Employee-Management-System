package com.test.GUI.service;

import com.test.GUI.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAllDepartments();
    Department getDepartmentById(Long id);
    void saveDepartment(Department department);
    void deleteDepartment(Long id);
}
