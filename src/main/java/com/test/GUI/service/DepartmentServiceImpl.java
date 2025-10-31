package com.test.GUI.service;

import com.test.GUI.entity.Department;
import com.test.GUI.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService{
    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Long id){
        return departmentRepository.findById(id).orElse(null);
    }

    @Override
    public void saveDepartment(Department department){
        departmentRepository.save(department);
    }

    @Override
    public void deleteDepartment(Long id){
        departmentRepository.deleteById(id);
    }
}
