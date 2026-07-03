package first.example.HEHE.Employee;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {
    boolean existsByEmail(String email);
    boolean existsByPhNo(String phNo);
    Page<EmployeeEntity> findByDepartmentEntity_DepartmentId(Long id, Pageable pageable);
}
