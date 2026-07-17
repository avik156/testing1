package com.api_exmaple.controller;

import com.api_exmaple.dto.APIResponce;
import com.api_exmaple.dto.EmployeeDto;
import com.api_exmaple.dto.EmployeeResponseDto;
import com.api_exmaple.service.EmployeeService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @PostMapping("/add")
    public ResponseEntity<APIResponce<?>> addEmployee(
          @Valid @RequestBody EmployeeDto employeeDto,
          BindingResult result
    ){
        if(result.hasErrors()){
            APIResponce<String> response=new APIResponce<>();
            String message = result.getFieldError().getDefaultMessage();
            response.setData(message);
            response.setValue(500);
            response.setMassage("Error");
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        EmployeeDto emp = employeeService.saveEmployees(employeeDto);

        if(emp!=null){
            APIResponce<EmployeeDto> response=new APIResponce<>();
            response.setMassage("CREATED");
            response.setValue(201);
            response.setData(emp);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        else{
            APIResponce<EmployeeDto> response=new APIResponce<>();
            response.setMassage("Something went wrong");
            response.setValue(500);
            response.setData(emp);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<APIResponce<String>> deleteEmployeeById(
            @RequestParam long id
    ){
        employeeService.deleteEmployees(id);
        APIResponce<String> responce=new APIResponce<>();
        responce.setMassage("CREATED");
        responce.setValue(201);
        responce.setData("Sucessfully deleted the data");
        return new ResponseEntity<>(responce,HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<APIResponce<EmployeeDto>> getEmployeeById(
            @PathVariable long id
    ){
        EmployeeDto employeeDto = employeeService.findEmployeeById(id);
        APIResponce<EmployeeDto> response=new APIResponce<>();
        response.setMassage("Fetched");
        response.setValue(200);
        response.setData(employeeDto);
        return  new ResponseEntity<>(response,HttpStatus.OK);
    }

    //http://localhost:8080/api/v1/employee/all?pageNo=0&pageSize=5&sortBy=name&sortDir=dsc
    @GetMapping("/all")
    public ResponseEntity<APIResponce<?>> getAllEmployees(
            @RequestParam(name="pageNo",defaultValue = "0", required = false) int pageNo,
            @RequestParam(name="pageSize",defaultValue = "2",required = false) int pageSize,
            @RequestParam(name="sortBy",defaultValue = "id",required = false) String sortBy,
            @RequestParam(name="sortDir",defaultValue = "id",required = false) String sortDir
    ){
        EmployeeResponseDto employeeResponseDtos= employeeService.getAllEmployess(pageNo,pageSize,sortBy,sortDir);
        APIResponce<EmployeeResponseDto> responce=new APIResponce<>();
        responce.setMassage("Fetched all data");
        responce.setValue(200);
        responce.setData(employeeResponseDtos);

        return new ResponseEntity<>(responce,HttpStatus.OK);
    }
}
