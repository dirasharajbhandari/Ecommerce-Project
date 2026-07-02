package Ecommerce.ecommerce.Controller;
import Ecommerce.ecommerce.Entity.*;
import Ecommerce.ecommerce.Servicer.CartItemServicer;
import Ecommerce.ecommerce.Servicer.CartServicer;
import Ecommerce.ecommerce.Servicer.ProductServicer;
import Ecommerce.ecommerce.Servicer.UserServicer;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/ecommerce")
public class CartContoller {

    @Autowired
    ProductServicer productServicer;

    @Autowired
    CartServicer cartServicer;

   @Autowired
    UserServicer userServicer;

   @Autowired
    CartItemServicer cartItemServicer;
    @GetMapping("/cart")
    public String cartPage(Model model, HttpSession session) {
        RegisterUser user = (RegisterUser) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/ecommerce/login";
        }

        CartTable cart = cartServicer.findByRegisterId(user.getRegisterid());
        if (cart == null) {
            // If the user doesn't have a cart, create an empty one? Or just show empty.
            model.addAttribute("cartItems", new ArrayList<>());
            return "CartPage";
        }

        List<CartItem> items = cartItemServicer.getItemsByCartId(cart.getCart_id());
        model.addAttribute("cartItems", items);
        return "CartPage";
    }
    @PostMapping("cart/add/{id}")
    public String cartaddpage(@PathVariable Long id, HttpSession session,Model model)
    {
        RegisterUser user = (RegisterUser) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/ecommerce/login";
        }

        Product product = productServicer.getProductById(id);
        CartTable cart = cartServicer.findByRegisterId(user.getRegisterid());

        if(cart==null)
        {
            cart = new CartTable();
            cart.setCustomer_id(user);   // IMPORTANT FIX
            cartServicer.save(cart);
        }

        CartItem item = new CartItem();
        item.setCart_id(cart);
        item.setProduct_id(product);
        item.setCart_quantity(1);

        cartItemServicer.save(item);

        return "redirect:/ecommerce/cart";
    }
    @GetMapping("/cart/delete/{id}")
    public String delete(@PathVariable Long id)
    {
        cartItemServicer.deleteById(id);
        return "redirect:/ecommerce/cart";

    }
    @GetMapping("/cart/increase/{id}")
    public String increasequantity(@PathVariable Long id)
    {
        cartItemServicer.increaseById(id);
        return "redirect:/ecommerce/cart";
    }
    @GetMapping("/cart/decrease/{id}")
    public String decreasequantity(@PathVariable Long id)
    {
        cartItemServicer.decreaseById(id);
        return "redirect:/ecommerce/cart";
    }
}
