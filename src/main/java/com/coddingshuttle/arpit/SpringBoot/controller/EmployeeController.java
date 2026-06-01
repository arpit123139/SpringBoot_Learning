package com.coddingshuttle.arpit.SpringBoot.controller;

import com.coddingshuttle.arpit.SpringBoot.dto.EmployeeDTO;
import com.coddingshuttle.arpit.SpringBoot.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/employees")
public class EmployeeController {


    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping(path = "/{id}")    // URL -- /employees/123
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id){
        EmployeeDTO employeeDTO= employeeService.getEmployeeById(id);
        if(employeeDTO==null)
                throw new NoSuchElementException("Employee Not Found");

        return ResponseEntity.ok(employeeDTO);

    }

    @GetMapping()
    public List<EmployeeDTO> getAll(){
        return employeeService.getAll();
    }


    @PostMapping
    public EmployeeDTO createEmployee(@RequestBody @Valid EmployeeDTO inputEmployee){
        return employeeService.createEmployee(inputEmployee);
    }

    @PutMapping(path = "/{id}")
    public EmployeeDTO updateEmployeeById(@RequestBody EmployeeDTO employeeDTO,@PathVariable Long id){
        return employeeService.updateEmployeeById(id,employeeDTO);
    }

    @DeleteMapping(path = "/{id}")
    public boolean deleteEmployeeById(@PathVariable Long id){
        return employeeService.deleteEmployeeById(id);
    }
    @PatchMapping(path = "/{id}")
    public EmployeeDTO updatePartialEmployeeById(@RequestBody Map<String,Object> update, @PathVariable Long id){


        return employeeService.updatePartialEmployeeById(update,id);
    }


}
