package Ecommerce.ecommerce.Repo;

import Ecommerce.ecommerce.Entity.CartItem;
import Ecommerce.ecommerce.Entity.CartTable;
import Ecommerce.ecommerce.Entity.RegisterUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepo extends JpaRepository<CartItem, Long> {

    @Query("SELECT c FROM CartItem c WHERE c.cart = :cart ORDER BY c.cartitem_id ASC")
    List findByCartOrderedById(@Param("cart") CartTable cart);
}