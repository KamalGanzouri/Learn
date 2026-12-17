package org.kganzouri.learn.controller;

import org.kganzouri.learn.entity.Employee;
import org.kganzouri.learn.repo.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeRepository employeeRepository;

    public EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees(){
        return ResponseEntity.ok().body(employeeRepository.findAllEmployee());
    }

    @PostMapping
    public ResponseEntity<Boolean> addEmployee(@RequestBody Employee employee){
        employeeRepository.saveEmployee(employee);
        return ResponseEntity.ok().body(Boolean.TRUE);
    }
}
