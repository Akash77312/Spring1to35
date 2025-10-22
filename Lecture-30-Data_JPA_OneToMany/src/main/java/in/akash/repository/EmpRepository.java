package in.akash.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.akash.entity.Employee;

public interface EmpRepository extends JpaRepository<Employee, Integer>{

}
