package com.example.EmployeProject.Service;

import com.example.EmployeProject.Entity.Employe;
import com.example.EmployeProject.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    public List<Employe> getstaffdata() {
        return employeeRepository.getstaffdata();
    }

    @Transactional
    public Employe saveEmployee(Employe employe) {
        return employeeRepository.saveEmployee(employe);
    }

    public List<Employe> getSalary() {
        return employeeRepository.getSalary();
    }

    public List<Employe> getMaxSalary() {
        return employeeRepository.getMaxSalary();
    }

    public List<Employe> getExperience() {
        return employeeRepository.getExperience();
    }

    public List<Employe> getMinExperience() {
        return employeeRepository.getMinExperience();
    }

    public List<Employe> getTrainer() {
        return employeeRepository.getTrainer();
    }

    public List<Employe> getNotTrainer() {
        return employeeRepository.getNotTrainer();
    }

    public Employe updateSalary(int id, double salary) {
        return employeeRepository.updateSalary();
    }
}