package restsonarqubeexample.repository;


import org.springframework.data.jpa.repository.Query;
import restsonarqubeexample.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository
            extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e WHERE e.name = '" + "?1" + "'")  ////  ISSUE 5 : Incorrect string concatenation in JPQL (bad practice)
    Employee findByName(String name);
}