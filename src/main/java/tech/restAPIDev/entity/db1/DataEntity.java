package tech.restAPIDev.entity.db1;



import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "posted_resource")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataEntity {
	
	@Id
	private int resourceid;
	

	private String filename;
	

	private String title;
	

	private String description;
	
	private String resourceConditionStore;
	
	
	private BigDecimal price;
	

	private String pickupLocation;
	
	
	private String datetime;
}

