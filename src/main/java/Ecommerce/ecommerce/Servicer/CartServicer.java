package Ecommerce.ecommerce.Servicer;

import Ecommerce.ecommerce.Entity.CartTable;
import Ecommerce.ecommerce.Repo.CartRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CartServicer {

    @Autowired
    CartRepo cartRepo;
    public void save(CartTable cartTable)
    {
        cartRepo.save(cartTable);
    }

    public CartTable findByRegisterId(Long id)
    {
        return cartRepo.findById(id).orElse(null);
    }


}
