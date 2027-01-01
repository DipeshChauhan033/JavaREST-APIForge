package tech.restAPIDev.service;

import java.time.LocalDate;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.restAPIDev.dto.EmployeeDTO;
import tech.restAPIDev.entity.db2.EmployeeEntity;
import tech.restAPIDev.repository.db2.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired	 
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public EmployeeEntity saveEmployee(EmployeeDTO dto) {
		
		EmployeeEntity employeeEntity = modelMapper.map(dto, EmployeeEntity.class);
		employeeEntity.setDate(LocalDate.now().toString());
		return employeeRepository.save(employeeEntity);
		
	}

	
}
