package tech.restAPIDev.service;

import org.springframework.stereotype.Service;

import tech.restAPIDev.dto.EmployeeDTO;
import tech.restAPIDev.entity.db2.EmployeeEntity;

public interface EmployeeService {
	EmployeeEntity saveEmployee(EmployeeDTO dto);
}
