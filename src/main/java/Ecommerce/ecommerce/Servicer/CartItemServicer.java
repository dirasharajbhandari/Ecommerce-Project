package Ecommerce.ecommerce.Servicer;
import Ecommerce.ecommerce.Entity.CartItem;
import Ecommerce.ecommerce.Entity.CartTable;
import Ecommerce.ecommerce.Entity.RegisterUser;
import Ecommerce.ecommerce.Repo.CartItemRepo;
import Ecommerce.ecommerce.Repo.CartRepo;
import Ecommerce.ecommerce.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CartItemServicer {

    @Autowired
    CartItemRepo cartItemRepo;

    @Autowired
    CartServicer cartServicer;

    @Autowired
    UserRepo userRepo;
    public void save(CartItem cartItem)
    {
        cartItemRepo.save(cartItem);
    }

    public List<CartItem> getItem() {
        return cartItemRepo.findAll();
    }

    public List<CartItem> getItemsByCartId(Long cartId) {
        List<CartItem> allItems = cartItemRepo.findAll();
        return allItems.stream()
                .filter(item -> item.getCart_id().getCart_id().equals(cartId))
                .collect(Collectors.toList());
    }

    public void deleteById(Long id) {
        cartItemRepo.deleteById(id);
    }
    public void increaseById(Long id) {

        CartItem cartItem =cartItemRepo.findById(id).orElse(null);
        assert cartItem != null;
        cartItem.setCart_quantity(cartItem.getCart_quantity()+1);
        cartItemRepo.save(cartItem);

    }

    public void decreaseById(Long id) {

        CartItem cartItem = cartItemRepo.findById(id).orElse(null);
        if(cartItem!=null) {
            int newQuanity = cartItem.getCart_quantity() - 1;
            if (newQuanity < 1) {
                cartItemRepo.delete(cartItem);
            } else {
                cartItem.setCart_quantity(newQuanity);
                cartItemRepo.save(cartItem);
            }
        }
    }
}
