package tech.restAPIDev.repository.db2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import tech.restAPIDev.dto.EmployeeDTO;
import tech.restAPIDev.entity.db2.EmployeeEntity;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer>{


}
