package com.example.EmployeProject.Controller;

import com.example.EmployeProject.Entity.Employe;
import com.example.EmployeProject.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("empdata")
    public List<Employe> getstaffdata(){
        return employeeService.getstaffdata();
    }

    @GetMapping("salary")
    public List<Employe> getSalary(){
        return employeeService.getSalary();
    }

    @GetMapping("experience")
    public List<Employe> getExperience(){
        return employeeService.getExperience();
    }


    @GetMapping("maxsalary")
    public List<Employe> getMaxSalary(){
        return employeeService.getMaxSalary();
    }

    @GetMapping("minexp")
    public List<Employe> getMinExperience(){
        return employeeService.getMinExperience();
    }

    @GetMapping("trainer")
    public List<Employe> getTrainer(){
        return employeeService.getTrainer();
    }

    @GetMapping("nottrainer")
    public List<Employe> getNotTrainer(){
        return employeeService.getNotTrainer();
    }

    @PostMapping("empdata")
    public Employe addEmployee(@RequestBody Employe employe){
        return employeeService.saveEmployee(employe);
    }

    @PutMapping("/update/{id}/{salary}")
    public Employe updateSalary(@PathVariable int id,@PathVariable double salary){
        return employeeService.updateSalary(id,salary);
    }
}