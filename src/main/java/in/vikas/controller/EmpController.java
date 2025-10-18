package in.vikas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.vikas.exception.RecordNotFoundException;
import in.vikas.model.Employee;
import in.vikas.service.EmpServiceIMPL;

@RestController
@RequestMapping("/employees")
public class EmpController {

	@Autowired
	private EmpServiceIMPL empService;
	
	@PostMapping("/save")
	public ResponseEntity<Employee> save(@RequestBody Employee employee){
		
		return ResponseEntity.ok(empService.saveEmp(employee)); 
	
	}
	
	
	@GetMapping("/find/{empId}")
	public ResponseEntity<Employee> findById(@PathVariable Integer empId){

		return ResponseEntity.ok(empService.findById(empId));
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<List<Employee>> findAll(){

		return ResponseEntity.ok(empService.findAll());
	}

	@PutMapping("/update/{empId}")
	public ResponseEntity<Employee> update(@PathVariable Integer empId,@RequestBody Employee emp){
		
		Employee findById = empService.findById(empId);
		
		if(findById==null) {
			throw new RecordNotFoundException("Sorry, record Not Found...!");
		}else {
			findById.geteId();
			findById.geteName();
			findById.geteSal();
		}
		
		return ResponseEntity.ok(empService.updateEmp(findById));
	} 

	@DeleteMapping("/delete/{empId}")
	public ResponseEntity<String> delete(@PathVariable Integer empId){
		empService.deleteById(empId);
		
		return ResponseEntity.ok("Data Deleted Successfully..!");
	}
}
