package Ecommerce.ecommerce.Repo;

import Ecommerce.ecommerce.Entity.CartItem;
import Ecommerce.ecommerce.Entity.CartTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepo extends JpaRepository<CartTable,Long> {

    @Query("SELECT c FROM CartTable c WHERE c.customer_id.registerid = :id")
    CartTable findByRegisterId(@Param("id") Long id);
}
