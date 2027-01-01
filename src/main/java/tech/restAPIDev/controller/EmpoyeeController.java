package tech.restAPIDev.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.restAPIDev.dto.EmployeeDTO;
import tech.restAPIDev.entity.db2.EmployeeEntity;
import tech.restAPIDev.service.EmployeeService;

@RestController
@RequestMapping("/employeeOPS")
public class EmpoyeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	//Save
	
	@PostMapping("/employee")
	public ResponseEntity<?> saveData(@RequestBody EmployeeDTO dto) {
			EmployeeEntity saveEmployee = employeeService.saveEmployee(dto);
			//return ResponseEntity.status(HttpStatus.CREATED).body(saveEmployee);
			
			return new ResponseEntity<EmployeeEntity>(saveEmployee,HttpStatus.CREATED);
	}
	//Read by Id
	
	//Read All
	
	//Update
	
	//Partial Update
	
	//Delete
}
