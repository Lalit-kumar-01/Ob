package first.example.HEHE.Department;


import first.example.HEHE.Employee.Employee;
import first.example.HEHE.Employee.EmployeeEntity;
import first.example.HEHE.Employee.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



import java.util.ArrayList;
import java.util.List;


@Service
public class DepartmentServiceImpl implements DepartmentService {
    @Autowired
    DepartmentRepository departmentRepository;


    @Autowired
    EmployeeRepository employeeRepository;

    @Override
    public Department createDepartment(Department department) {
        DepartmentEntity departmentEntity = new DepartmentEntity();
        BeanUtils.copyProperties(department,departmentEntity);
        departmentRepository.save(departmentEntity);

        return department;
    }

    @Override
    public List<Department> getDepartment() {
        List<DepartmentEntity> entities = departmentRepository.findAll();
        List<Department> dep = new ArrayList<>();

        for( DepartmentEntity ent : entities){
            Department ob = new Department();
            ob.setDepartmentId(ent.getDepartmentId());
            ob.setDepartmentName(ent.getDepartmentName());
            dep.add(ob);
        }


        return dep;
    }

    @Override
    public Page<Employee> getDepartmentById(Long Id , int page, int size ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EmployeeEntity> employeeEntityPage=
                employeeRepository.findByDepartmentEntity_DepartmentId(Id,pageable);
        return employeeEntityPage.map(employeeEntity->{
            Employee emp =new Employee();
            BeanUtils.copyProperties(employeeEntity,emp);
            emp.setDepartmentId(employeeEntity.getDepartmentEntity().getDepartmentId());
            return emp;
        });
      }



    @Override
    public Boolean deleteDepartmentById(Long Id) {
        departmentRepository.findById(Id).orElseThrow(()-> new RuntimeException( "department not found"));
         departmentRepository.deleteById(Id);
        return true;
    }
}
