package tech.restAPIDev.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
	private int eid;
	private String ename;
	private double esalary;
	private String eaddress;
	private String mobileno;
	
}
