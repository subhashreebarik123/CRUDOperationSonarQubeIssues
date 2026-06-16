package restsonarqubeexample.service;

import restsonarqubeexample.dto.EmployeeDto;
import restsonarqubeexample.entity.Employee;
import restsonarqubeexample.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
    public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeDto saveEmployee(EmployeeDto dto) {

        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setDepartment(dto.getDepartment());

        Employee saved = repository.save(emp);

        return null;  //// ISSUE 3 : Returning null instead of meaningful response
    }

    public List<EmployeeDto> getAllEmployees() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public EmployeeDto getEmployeeById(Long id) {

        Employee emp = repository.findById(id)
                .orElse(null);  //// ISSUE  4  : Null pointer risk

        return mapToDTO(emp);
    }

    public EmployeeDto updateEmployee(Long id, EmployeeDto dto) {

        Employee emp = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        emp.setName(dto.getName());
        emp.setDepartment(dto.getDepartment());

        return mapToDTO(repository.save(emp));
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    private EmployeeDto mapToDTO(Employee emp) {
        return new EmployeeDto(
                emp.getId(),
                emp.getName(),
                emp.getDepartment()
        );
    }
    }
