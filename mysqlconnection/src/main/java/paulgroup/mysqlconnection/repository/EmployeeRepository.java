package paulgroup.mysqlconnection.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import paulgroup.mysqlconnection.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
   // all crud database methods
}
