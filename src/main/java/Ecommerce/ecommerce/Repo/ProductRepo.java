package Ecommerce.ecommerce.Repo;

import Ecommerce.ecommerce.Entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long>{


    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.product_price <= :maxPrice")
    List<Product> filterProducts(
            @Param("category") String category,
            @Param("maxPrice") String maxPrice
    );
}
