package restsonarqubeexample.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeDto {

    private Long id;
    private String name;
    private String department;

    public EmployeeDto(Long id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
}
