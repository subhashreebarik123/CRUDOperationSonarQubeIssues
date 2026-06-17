package restsonarqubeexample.repository;


import org.springframework.data.jpa.repository.Query;
import restsonarqubeexample.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository
            extends JpaRepository<Employee, Long> {

}