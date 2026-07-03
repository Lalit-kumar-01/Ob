package first.example.HEHE.Department;

import first.example.HEHE.Employee.Employee;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class Department {
    private Long  departmentId;
    @NotBlank
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = "Only letters are allowed"
    )
    @Size(min=2, max=10, message = "Department name must contain at least 2 characters")
    private String departmentName;


    private List<Employee> employees;
}
