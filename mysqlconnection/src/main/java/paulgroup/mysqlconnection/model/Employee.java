package paulgroup.mysqlconnection.model;


//import jakarta.persistence.Entity;
//import jakarta.persistence.Table;
import lombok.*;
import jakarta.persistence.* ;

@Entity
@Data

@NoArgsConstructor
@AllArgsConstructor
@Table(name="employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private long id ;
    @Column(name = "first_name")
   private String firstname ;
    @Column(name ="last_name")
   private String lastName ;
    @Column(name = "Email")
   private String emailId ;
}
