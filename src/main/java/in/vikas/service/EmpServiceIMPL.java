package in.vikas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.vikas.model.Employee;
import in.vikas.repo.EmpRepo;

@Service
public class EmpServiceIMPL {

	@Autowired
	private EmpRepo empRepo;
	
	public Employee saveEmp(Employee emp) {
		
		return empRepo.save(emp);
	}
	
	public Employee findById(Integer empId) {
		
		return empRepo.findById(empId).orElse(null);
	}
	
	public List<Employee> findAll(){
		
		return empRepo.findAll(); 
	}
	
	public Employee updateEmp(Employee emp) {
		return empRepo.save(emp);
	}
	
	public void deleteById(Integer empId) {
		empRepo.deleteById(empId);
	}
}
