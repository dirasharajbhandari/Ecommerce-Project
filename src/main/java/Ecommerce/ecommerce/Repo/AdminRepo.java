package Ecommerce.ecommerce.Repo;

import Ecommerce.ecommerce.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepo extends JpaRepository<Admin, Long> {
    Admin findByadminemail(String email);

}
