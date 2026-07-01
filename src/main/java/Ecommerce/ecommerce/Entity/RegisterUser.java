package Ecommerce.ecommerce.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "register")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class RegisterUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "register_id")
    private Long registerid;


    @Column(name = "register_email" , nullable = false, unique = true)
    private String registeremail;


    @Column(name = "register_name")
    private String registername;


    @Column(name = "register_pass")
    private String registerpass;

}
