package in.vikas.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.vikas.model.Employee;

public interface EmpRepo extends JpaRepository<Employee, Integer>{

}
