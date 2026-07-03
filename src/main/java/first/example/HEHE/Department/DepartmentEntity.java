package first.example.HEHE.Department;


import first.example.HEHE.Employee.EmployeeEntity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name="omo")
public class DepartmentEntity {
    private String departmentName;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;


    @OneToMany(mappedBy = "departmentEntity")
    private List<EmployeeEntity> employees;

}