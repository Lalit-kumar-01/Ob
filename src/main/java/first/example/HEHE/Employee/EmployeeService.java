package first.example.HEHE.Employee;

import org.springframework.data.domain.Page;


public interface EmployeeService {
    Employee CreateEmployee(Employee employee);
    Page<Employee> ReadEmployees(int page, int size);
    boolean deleteEmployee(Long id);
    Employee GetEmployeeById(Long Id);
    String UpdateEmployeeById(EmpUpdateDto employee , Long id);
}


