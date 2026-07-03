package first.example.HEHE.Employee;
import first.example.HEHE.Department.DepartmentEntity;
import first.example.HEHE.Department.DepartmentRepository;
import first.example.HEHE.exception.EmployeeNotFoundException;
import first.example.HEHE.exception.ValidationException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;


import org.springframework.stereotype.Service;


import org.springframework.data.domain.Pageable;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;


    @Autowired
    private DepartmentRepository departmentRepository;


    @Override
    public Employee CreateEmployee(Employee employee) {
        List<String> errors = new ArrayList<>();
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            errors.add("Email already exists");
        }

        if (employeeRepository.existsByPhNo(employee.getPhNo())) {
            errors.add("Phone number already exists");
        }
// wrote this here because I didn't want to add one more exception class so this error will go straight in the ist as well oh yeah hehe
      DepartmentEntity department = null;
        Optional<DepartmentEntity> optionalDepartment=
                departmentRepository.findById(employee.getDepartmentId());
        if(optionalDepartment.isPresent())
            department = optionalDepartment.get();
        else{
          errors.add("department not found");
      }


        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
        EmployeeEntity employeeEntity = new EmployeeEntity();
        BeanUtils.copyProperties(employee, employeeEntity);
        employeeEntity.setDepartmentEntity(department);

        employeeRepository.save(employeeEntity);
        return employee;
    }

    @Override
    public Page<Employee> ReadEmployees(int page , int size) {
        Pageable pageable =PageRequest.of(page, size);
        Page<EmployeeEntity> employeePage = employeeRepository.findAll(pageable);
        return employeePage.map(employeeEntity->{
            Employee emp = new Employee();
           BeanUtils.copyProperties(employeeEntity,emp);
           emp.setDepartmentId(employeeEntity.getDepartmentEntity().getDepartmentId());
            return emp;
        });
    }

    @Override
    public boolean deleteEmployee(Long id) {
        employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        employeeRepository.deleteById(id);
        return true;
    }

    @Override
    public Employee GetEmployeeById(Long Id) {

        Employee empl = new Employee();
        EmployeeEntity ob = employeeRepository.findById(Id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        BeanUtils.copyProperties(ob, empl);
        empl.setDepartmentId(ob.getDepartmentEntity().getDepartmentId());
        return empl;
    }

    @Override
    public String UpdateEmployeeById(EmpUpdateDto employee, Long id) {
        List<String> err = new ArrayList<>();
        EmployeeEntity momo=  employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        if (employee.getEmail()!=null && employeeRepository.existsByEmail(employee.getEmail())){
            err.add("Email already exists");
        }

        if(employee.getPhNo()!=null && employeeRepository.existsByPhNo(employee.getPhNo())){
            err.add("PhNo already exists");
        }

        if(!err.isEmpty()){
            throw new ValidationException(err);
        }
        // with this we check validation hehe
        // And now you challenged me right, but I am ob always remember this hehe

        if(employee.getName()!=null){

            momo.setName(employee.getName());
        }

        if(employee.getEmail()!=null){
            momo.setEmail(employee.getEmail());
        }

        if(employee.getPhNo()!=null){
            momo.setPhNo(employee.getPhNo());
        }
        employeeRepository.save(momo);
        return "updated successfully";
    }
}
