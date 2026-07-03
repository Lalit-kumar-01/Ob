package first.example.HEHE.Department;

import first.example.HEHE.Employee.Employee;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DepartmentService {
    Department createDepartment(Department department);
  List<Department> getDepartment();
  Page<Employee> getDepartmentById(Long Id , int page , int size);
  Boolean deleteDepartmentById(Long Id);

}
