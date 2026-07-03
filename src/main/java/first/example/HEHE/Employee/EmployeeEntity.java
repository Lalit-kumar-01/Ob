package first.example.HEHE.Employee;

import first.example.HEHE.Department.DepartmentEntity;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="emp_db")
public class EmployeeEntity {
    private String name;

    @Column(unique = true)
    private String phNo;
    @Column(unique = true)
    private String email;
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "department_Id")
    private DepartmentEntity departmentEntity;

}
