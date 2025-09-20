package com.hemanta.redis_spring_boot_crud;

import org.hibernate.StaleObjectStateException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cache/employee")
public class EmployeeCacheController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id) {
        Optional<Employee> employee = employeeService.getEmployee(id);

        return employee.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());

        /*
            if(employee.isPresent())
        {
            ResponseEntity.ok();
        }
        else {
            ResponseEntity.notFound().build();
        }
        */

        //new ResponseEntity<Employee>(employee, HttpStatus.OK);

    }

    @GetMapping
    public List<Employee> getAllProducts() {
        return employeeService.getAllProducts();
    }

    @PostMapping
    public Employee createProduct(@RequestBody Employee product) {
        return employeeService.saveEmployee(product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee product) {
        Optional<Employee> existingEmployee = employeeService.getEmployee(id);
    //    try {
            if (existingEmployee.isPresent()) {
                product.setId(id);
                return ResponseEntity.ok(employeeService.saveEmployee(product));
            } else {
                return ResponseEntity.notFound().build();
            }
      /*  } catch (StaleObjectStateException ex) {
            //throw new ConflictException("Employee record was modified by another transaction. Please reload and try again.");
            ex.getMessage();
      */  }




    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        Optional<Employee> product = employeeService.getEmployee(id);
        if (product.isPresent()) {
            employeeService.deleteEmployee(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
