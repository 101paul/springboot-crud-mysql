package paulgroup.mysqlconnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import paulgroup.mysqlconnection.model.Employee;
import paulgroup.mysqlconnection.repository.EmployeeRepository;

@SpringBootApplication
public class MysqlconnectionApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(MysqlconnectionApplication.class, args);
	}
    @Autowired
	private EmployeeRepository employeeRepository ;
	@Override
	public void run(String... args) throws Exception {
		Employee employee1= new Employee() ;
		employee1.setFirstname("jack") ;
		employee1.setLastName("paul") ;
		employee1.setEmailId("jack@gmailcom") ;
		employeeRepository.save(employee1) ;

		Employee employee2 = new Employee() ;
		employee2.setFirstname("raj") ;
		employee2.setLastName("sinha") ;
		employee2.setEmailId("raj@gmailcom") ;
		employeeRepository.save(employee2) ;
	}
}
