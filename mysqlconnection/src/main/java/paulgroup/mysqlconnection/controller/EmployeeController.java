package paulgroup.mysqlconnection.controller;


import org.hibernate.ResourceClosedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import paulgroup.mysqlconnection.exception.ResorceNotFoundException;
import paulgroup.mysqlconnection.model.Employee;
import paulgroup.mysqlconnection.repository.EmployeeRepository;

import java.util.List;


@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {
    @Autowired
    private EmployeeRepository employeeRepository ;


    @GetMapping
    public List<Employee> getAllEmployee(){
        return employeeRepository.findAll() ;
    }

    // build create employee REST API
    //@RequestBody -> this annotation converts basically json to java object
    @PostMapping("/post")
    public Employee createEmployee(@RequestBody Employee employee){
        return employeeRepository.save(employee) ;
    }

    // build get employee by id REST API
    @GetMapping("{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable long id){
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResorceNotFoundException("Employee not exist with id "+id));
        return ResponseEntity.ok(employee) ;
    }

    // build update employee REST API
    @PutMapping("{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable long id ,@RequestBody  Employee employeeDetails){
       Employee updateEmployee = employeeRepository.findById(id)
               .orElseThrow(() -> new ResorceNotFoundException("Employee not exist with id : "+id));

       updateEmployee.setFirstname(employeeDetails.getFirstname()) ;
       updateEmployee.setLastName(employeeDetails.getLastName()) ;
       updateEmployee.setEmailId(updateEmployee.getEmailId());

       employeeRepository.save(updateEmployee) ;

       return ResponseEntity.ok(updateEmployee) ;
    }
}
