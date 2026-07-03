package first.example.HEHE.Employee;

import jakarta.validation.constraints.Email;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmpUpdateDto {
   // @NotBlank(message = "Name cannot be blank")
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = "Only letters allowed"
    )
    @Size(min=3,max =10,message = "name must contain at least 3 characters and maximum 10 characters")
    private String name;

  //  @NotBlank(message = "PhNo cannot be empty ")
    @Pattern(
            regexp ="^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits"
    )

    private String phNo;
  //  @NotBlank(message = "this field cannot be blank")
    @Email
    private String email;
    private Long id;
}
