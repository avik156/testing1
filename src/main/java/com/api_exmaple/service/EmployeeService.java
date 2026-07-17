package com.api_exmaple.service;

import com.api_exmaple.dto.EmployeeDto;
import com.api_exmaple.dto.EmployeeResponseDto;

public interface EmployeeService {
    public EmployeeDto saveEmployees(EmployeeDto employeeDto);
    public void deleteEmployees(Long id);
    public EmployeeDto findEmployeeById(long id);
    public EmployeeResponseDto getAllEmployess(int pageNo, int pageSize, String sortBy, String sortDir);
}
