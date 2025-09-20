package com.hemanta.redis_spring_boot_crud;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;


    @Cacheable(value = "employees", key = "#id")
    public Optional<Employee> getEmployee(Long id){

        return employeeRepository.findById(id);
    }

    @CachePut(value = "employees")
    public Employee saveEmployee(Employee employee){

        return employeeRepository.save(employee);
    }


    @CacheEvict(value = "employees", key = "#id")
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    public List<Employee> getAllProducts() {
        return employeeRepository.findAll();
    }


}
