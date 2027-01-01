package tech.restAPIDev.controller;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import tech.restAPIDev.entity.db1.DataEntity;
import tech.restAPIDev.pojo.User;
import tech.restAPIDev.service.MyService;

//@RestController //Class Level , if use this than can remove controller annotation bcz it is @Controller+@ResponseBody
@Controller
@RequestMapping("/mystartup")
public class MyController {
	
	@Autowired
	public MyService myService;
	
	@GetMapping("/read")
	@ResponseBody
	public String msg(	) {
		return "Hello";
	}

	@GetMapping("/sales")
	@ResponseBody
	public Map<Integer, Integer> readSales(){
		return myService.readSales();
		
	}
	
	@GetMapping("/usersData")
	@ResponseBody
	public List<User> readUsersData(){
		User user1 = new User(101,"Jaydeep","7984648044","Gandhinagar");
		User user2= new User(102,"Mandeep","7984648055","Gandhinaar");
		User user3 = new User(103,"Sandeep","7984648066","Ahmedabadr");
		
		List<User> UserList = Arrays.asList(user1,user2,user3);
		
		return UserList;
	}
	
	
//	 @GetMapping("/readTableData") 
//	 @ResponseBody 
//	 public List<DataEntity> readTableData() { 
//		 List<DataEntity> allResources = myService.readAllResources(); 
//		 return allResources;  //Not Recommended
//	}
	 
	
	
	//ResponseEntity
	@GetMapping("/readTableData")
	@ResponseBody
	public ResponseEntity<Object> readTableData() {
		List<DataEntity> allResources = myService.readAllResources();
			//return ResponseEntity.notFound().build();
		
			//return ResponseEntity.ok(allResources);  //Data+Status
		
			return ResponseEntity.status(HttpStatus.FOUND).body(allResources); //Specific Status
	} 
}
