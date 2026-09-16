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

import java.util.List;

@Controller
@RequestMapping("/ecommerce")
public class CartController {

    @Autowired
    ProductServicer productServicer;

    @Autowired
    CartServicer cartServicer;

   @Autowired
    UserServicer userServicer;

   @Autowired
    CartItemServicer cartItemServicer;

    @GetMapping("/cart")
    public String cartPage(HttpSession session, Model model) {

        RegisterUser user = (RegisterUser) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/ecommerce/login";
        }

        System.out.println("User ID: " + user.getRegisterid());

        CartTable cart = cartServicer.findByRegisterId(user.getRegisterid());

        System.out.println("Cart: " + cart);

        if (cart == null) {
            model.addAttribute("cartItems", List.of());
            model.addAttribute("totalAmount", 0.0);
            return "CartPage";
        }

        List<CartItem> items = cartItemServicer.findByCart(cart);

        model.addAttribute("cartItems", items);
        model.addAttribute("totalAmount", 0.0);
        return "CartPage";
    }
    @PostMapping("/cart/add/{id}")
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
        item.setCart(cart);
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

    @PostMapping("/cart/total")
    public String calculate(@RequestParam (required = false , name = "selectedItems") List<Long> selectedItems, HttpSession session, Model model)
    {
        RegisterUser registerUser = (RegisterUser) session.getAttribute("loggedInUser");

        if(registerUser == null)
        {
            return "redirect:/ecommerce/login";
        }

        //now see the logged in user ko cart
        CartTable cart = cartServicer.findByRegisterId(registerUser.getRegisterid());
        List<CartItem> item = cartItemServicer.findByCart(cart);

        double total=0;
        if(selectedItems != null)
        {
            total = cartItemServicer.calculate(selectedItems);
        }
        model.addAttribute("cartItems",item);
        model.addAttribute("totalAmount",total);

        return "CartPage";
    }

}
