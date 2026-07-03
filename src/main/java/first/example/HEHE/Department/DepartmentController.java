package first.example.HEHE.Department;

import first.example.HEHE.Employee.Employee;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class DepartmentController {


    @Autowired
    DepartmentService departmentService;

   @GetMapping("Departments")
    public List<Department> getDepartment(){
        return departmentService.getDepartment();
    }

    @PostMapping("Departments")
    public Department createDepartment(@Valid @RequestBody Department department){
       return departmentService.createDepartment(department);
    }

    @GetMapping("Departments/{Id}")
    //Implement paginated employee retrieval by department
    public Page<Employee> getDepartmentById(@PathVariable Long Id , @RequestParam int page , @RequestParam int size  ){

       return departmentService.getDepartmentById(Id, page , size);
    }

    @DeleteMapping("Departments/{Id}")
    public String deleteDepartmentById(@PathVariable Long Id){
       if(departmentService.deleteDepartmentById(Id))
           return "Department deleted successfully";
       return "Department not found";
    }


}
