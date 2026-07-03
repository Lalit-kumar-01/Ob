package first.example.HEHE.Employee;

import first.example.HEHE.Department.Department;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class Employee {
    @NotBlank(message = "Name cannot be blank")
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = "Only letters allowed"
    )
    @Size(min=3,max =15,message = "name must contain at least 3 characters and maximum 10 characters")
    private String name;

    @NotBlank(message = "PhNo cannot be empty ")
    @Pattern(
            regexp ="^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits"
    )

    private String phNo;
    @NotBlank(message = "this field cannot be blank")
    @Email
    private String email;
    private Long id;

    private Long departmentId;
}
