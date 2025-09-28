package com.example.springMVCcrud.repository;

import com.example.springMVCcrud.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // custom queries if needed, e.g. List<Employee> findByDepartment(String department);
}
