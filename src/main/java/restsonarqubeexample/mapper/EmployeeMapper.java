package restsonarqubeexample.mapper;

import restsonarqubeexample.dto.EmployeeDto;
import restsonarqubeexample.entity.Employee;

public class EmployeeMapper {

    private EmployeeMapper() {
    }


    public static EmployeeDto toDTO(Employee e) {
            return new EmployeeDto(e.getId(), e.getName(), e.getDepartment());
        }
    }