package Ecommerce.ecommerce.Repo;

import Ecommerce.ecommerce.Entity.Order;
import Ecommerce.ecommerce.Entity.RegisterUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {

    List<Order> findByCustomer(RegisterUser customer);
}
