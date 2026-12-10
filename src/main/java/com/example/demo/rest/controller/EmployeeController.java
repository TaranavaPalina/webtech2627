package com.example.demo.rest.controller;

import com.example.demo.business.service.EmployeeService;
import com.example.demo.rest.model.EmployeeDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/hello")
    public String getHello() {
        return "Hello World";
    }

    // GET: alle Mitarbeitenden aus der Datenbank (200 OK)
    @GetMapping("/employees")
    public ResponseEntity<List<EmployeeDTO>> getEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // POST: neuen Mitarbeitenden speichern (201 Created, bei ungültigen Daten 400 Bad Request)
    @PostMapping("/employees")
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeDTO employee) {
        // die id vergibt die Datenbank, deshalb wird eine mitgeschickte id ignoriert
        EmployeeDTO newEmployee = new EmployeeDTO(null, employee.firstname(),
                employee.lastname(), employee.email());
        EmployeeDTO saved = employeeService.addEmployee(newEmployee);
        URI location = URI.create("/api/v1/employees/" + saved.id());
        return ResponseEntity.created(location).body(saved);
    }
}
