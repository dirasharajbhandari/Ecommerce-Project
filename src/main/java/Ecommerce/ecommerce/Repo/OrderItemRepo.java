package Ecommerce.ecommerce.Repo;

import Ecommerce.ecommerce.Entity.Order;
import Ecommerce.ecommerce.Entity.Order_Item;
import Ecommerce.ecommerce.Entity.RegisterUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepo extends JpaRepository<Order_Item,Long> {

    List<Order_Item> findByOrder_Customer(RegisterUser customer);
}
