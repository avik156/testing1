package com.api_exmaple.service;

import com.api_exmaple.dto.EmployeeDto;
import com.api_exmaple.dto.EmployeeResponseDto;
import com.api_exmaple.entity.Employees;
import com.api_exmaple.exception.RecordNotFoundException;
import com.api_exmaple.repository.EmployeesRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
    private EmployeesRepository employeesRepository;

    public EmployeeServiceImpl(EmployeesRepository employeesRepository) {
        this.employeesRepository = employeesRepository;
    }

    @Override
    public EmployeeDto saveEmployees(EmployeeDto employeeDto) {

        Employees e=new Employees();
        BeanUtils.copyProperties(employeeDto,e);

        if(employeesRepository.existsByEmailId(employeeDto.getEmailId())) {
            throw new RuntimeException("Email already exists");
        }

        if(employeesRepository.existsByMobile(employeeDto.getMobile())) {
            throw new RuntimeException("Mobile Number already exists");
        }

        Employees saveEmployee = employeesRepository.save(e);
        BeanUtils.copyProperties(saveEmployee,employeeDto);
        return employeeDto;
    }

    @Override
    public void deleteEmployees(Long id) {
        employeesRepository.deleteById(id);
    }

    @Override
    public EmployeeDto findEmployeeById(long id) {
        Optional<Employees> opEmp = employeesRepository.findById(id);
        if(opEmp.isPresent()){
            Employees emp = opEmp.get();
            EmployeeDto dto=new EmployeeDto();
            BeanUtils.copyProperties(emp,dto);
            return dto;
        }else{
            throw new RecordNotFoundException("Record not found");
        }
    }

    @Override
    public EmployeeResponseDto getAllEmployess(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort=sortDir.equalsIgnoreCase("asc")?Sort.by(Sort.Direction.ASC,sortBy):Sort.by(Sort.Direction.DESC,sortBy);
        Pageable pageable= PageRequest.of(pageNo,pageSize,sort);
        Page<Employees> pageEmp = employeesRepository.findAll(pageable);
        List<Employees> employees = pageEmp.getContent();
        List<EmployeeDto> dtos=new ArrayList<>();
        for(Employees e:employees){
            EmployeeDto dto=new EmployeeDto();
            BeanUtils.copyProperties(e,dto);
            dtos.add(dto);
        }

        EmployeeResponseDto response = new EmployeeResponseDto();

        response.setContent(dtos);
        response.setPageNo(pageEmp.getNumber());
        response.setPageSize(pageEmp.getSize());
        response.setTotalElements(pageEmp.getTotalElements());
        response.setTotalPages(pageEmp.getTotalPages());
        response.setFirst(pageEmp.isFirst());
        response.setLast(pageEmp.isLast());

        return response;
    }
}
