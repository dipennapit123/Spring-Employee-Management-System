package com.bway.springproject.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.bway.springproject.model.Employee;
import com.bway.springproject.model.Product;
import com.bway.springproject.repository.ProductRepository;
import com.bway.springproject.service.EmployeeService;

@RestController
public class EmployeeRestController {
	
	@Autowired
	private EmployeeService empService;
	
	@GetMapping("api/emp/list")
	public List<Employee> getAllEmployee() {
		return empService.getAllEmp();
	}
	
	@PostMapping("/api/emp/add")
	public String add(@RequestBody Employee emp) {
		
		empService.addEmp(emp);
		return "added success";
		
	}
	
	@GetMapping("/api/emp/{id}")
	public Employee getOne(@PathVariable("id") int id) {
		
		return empService.getEmpById(id);
		
	
		
	}
	
	@GetMapping("/api/emp/get/{id}")
	public ResponseEntity<Employee> getSingle(@PathVariable("id") int id){
		Employee emp=empService.getEmpById(id);
		if(emp==null)
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		return ResponseEntity.ok(emp);
	}
	
	@PutMapping("api/emp/update")
	public String update(@RequestBody Employee emp) {
		empService.updateEmp(emp);
		return "update success";
	}
	
	@DeleteMapping("/api/emp/delete/{id}")
	public String delete(@PathVariable("id") int id) {
		empService.deleteEmp(id);
		return "delete success";
	}
	
	@GetMapping("/api/emp/j2o")
	public String json2Object() {
		RestTemplate rest=new RestTemplate();
		Employee emp=rest.getForObject("http://localhost:8080/api/emp/1", Employee.class);
		
		
		
		return"FirstName ="+emp.getFname();
	}
	
	@GetMapping("/api/emp/ja2oa")
	public String jsonArrayToObjectArray() {
		RestTemplate temp=new RestTemplate();
		Employee[] emps=temp.getForObject("http://localhost:8080/api/emp/list", Employee[].class);
		return"FirstName ="+emps[2].getFname();
		
	}
	@Autowired
	private ProductRepository prodRepo;
	
	@GetMapping("/api/load")
	public String loadProducts() {
		RestTemplate temp=new RestTemplate();
		Product[] prods=temp.getForObject("https://fakestoreapi.com/products", Product[].class);
		
		prodRepo.saveAll(List.of(prods));
		return"success";
	}

}
