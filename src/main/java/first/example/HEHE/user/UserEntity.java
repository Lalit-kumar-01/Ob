package first.example.HEHE.user;

import jakarta.persistence.*;
import lombok.Data;



@Data
@Entity
@Table(name="Users")
public class UserEntity {
//    id
//    username
//    password
//    role


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private Role role;

}
