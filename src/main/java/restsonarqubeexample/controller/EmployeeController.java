package restsonarqubeexample.controller;

import restsonarqubeexample.dto.EmployeeDto;
import restsonarqubeexample.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public EmployeeDto saveEmployee(@RequestBody EmployeeDto dto) {
        System.out.println("Employee created");   ////  ISSUE 1: System.out.println instead of logger
        return service.saveEmployee(dto);
    }

    @GetMapping
    public List<EmployeeDto> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public EmployeeDto getEmployee(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public EmployeeDto updateEmployee(@PathVariable Long id,
                                      @RequestBody EmployeeDto dto) {
        return service.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) { ////  ISSUE 2 : Bad  rest response (String instead of response entity)
        service.deleteEmployee(id);
        return "Employee Deleted Successfully";
    }}


