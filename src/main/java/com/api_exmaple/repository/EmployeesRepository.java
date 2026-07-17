package com.api_exmaple.repository;

import com.api_exmaple.entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeesRepository extends JpaRepository<Employees, Long> {
    boolean existsByEmailId(String emailId);
    boolean existsByMobile(String mobile);
}