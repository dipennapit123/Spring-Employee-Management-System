package com.bway.springproject.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bway.springproject.model.Employee;
import com.bway.springproject.repository.EmployeeRepository;
import com.bway.springproject.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository empRepo;

	@Override
	public void addEmp(Employee emp) {

		empRepo.save(emp);

	}

	@Override
	public void deleteEmp(int id) {
		//

		empRepo.deleteById(id);

	}

	@Override
	public void updateEmp(Employee emp) {
		 Optional<Employee> existingEmp = empRepo.findById(emp.getId());
	        if (existingEmp.isPresent()) {
	            // To avoid overwriting the record if not existing, update only if found
	            empRepo.save(emp);
	        } else {
	            // Optionally throw an exception or handle the case where employee doesn't exist
	            throw new RuntimeException("Employee not found with id " + emp.getId());
	        }

	}

	@Override
	public Employee getEmpById(int id) {
		
		return empRepo.findById(id).get();
	}

	@Override
	public List<Employee> getAllEmp() {
		return empRepo.findAll();
	}

}
