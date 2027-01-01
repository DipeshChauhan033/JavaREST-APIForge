package tech.restAPIDev.entity.db2;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "EmployeesData")
public class EmployeeEntity {
	
	@Id
	private int eid;
	private String ename;
	private double esalary;
	private String eaddress;
	private String mobileno;
	private String date;
}
