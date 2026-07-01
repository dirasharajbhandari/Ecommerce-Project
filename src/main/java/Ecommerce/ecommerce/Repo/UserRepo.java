package Ecommerce.ecommerce.Repo;

import Ecommerce.ecommerce.Entity.RegisterUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<RegisterUser,Long> {
    RegisterUser findByregisteremail(String email);
}
