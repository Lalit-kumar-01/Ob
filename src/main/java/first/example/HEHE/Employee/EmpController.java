package first.example.HEHE.Employee;


import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
public class EmpController {

    @Autowired
    private EmployeeService employeeService;
    @GetMapping("employees")
    public Page<Employee> GetAllEmployees(@RequestParam int page, @RequestParam int size){

        return employeeService.ReadEmployees(page, size);
    }


    @PostMapping ("employees")
    public Employee createEmployee(@Valid @RequestBody Employee employee){
        return employeeService.CreateEmployee(employee);

    }


    @DeleteMapping("employees/{id}")
    public String deleteEmployee(@PathVariable Long id){
        if(employeeService.deleteEmployee(id))
            return "deleted successfully";
        return "not found";
    }


    @GetMapping("employees/{id}")
    public Employee GetEmployeeById(@PathVariable Long id){
        return employeeService.GetEmployeeById(id);
    }

    @PatchMapping("employees/{id}")
    public String UpdateEmployeeById(@Valid @RequestBody EmpUpdateDto employee, @PathVariable Long id){
        return employeeService.UpdateEmployeeById(employee, id);
    }

}
