package Ecommerce.ecommerce.Controller;

import Ecommerce.ecommerce.Entity.CartItem;
import Ecommerce.ecommerce.Entity.CartTable;
import Ecommerce.ecommerce.Entity.Order;
import Ecommerce.ecommerce.Entity.RegisterUser;
import Ecommerce.ecommerce.Repo.CartItemRepo;
import Ecommerce.ecommerce.Servicer.CartItemServicer;
import Ecommerce.ecommerce.Servicer.CartServicer;
import Ecommerce.ecommerce.Servicer.OrderServicer;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/ecommerce")
public class OrderController {

    @Autowired
    CartServicer cartServicer;
    @Autowired
    CartItemServicer cartItemServicer;
    @Autowired
    OrderServicer orderServicer;
    @Autowired
    CartItemRepo cartItemRepository;

    @PostMapping("/order/pay")
    public String payNow(@RequestParam (required = false, name = "selectedItems")List<Long> selectedItems ,
                         HttpSession session, Model model)
    {
        RegisterUser user = (RegisterUser) session.getAttribute("loggedInUser");

        if(user == null)
        {
            return "redirect:/ecommerce/login";
        }

        if (selectedItems == null || selectedItems.isEmpty()) {
            model.addAttribute("error", "Please select items");
            CartTable cart = cartServicer.findByRegisterId(user.getRegisterid());
            List<CartItem> items = cartItemServicer.findByCart(cart);
            model.addAttribute("cartItems", items);
            model.addAttribute("totalAmount", 0.0);
            return "CartPage";
        }

        Order order = orderServicer.createOrder(selectedItems,user);

        session.setAttribute("currentOrder", order);

        List<CartItem> cartItems = cartItemRepository.findAllById(selectedItems);

        double total = order.getOrder_totalAmount();
        model.addAttribute("selectedItems", cartItems);
        model.addAttribute("totalAmount", total);

        return "PaymentPage";

    }

    @GetMapping("/orders")
    public String order(HttpSession session,RegisterUser registerUser, Model model)
    {
        RegisterUser user = (RegisterUser) session.getAttribute("loggedInUser");
        if(user == null)
        {
            return "redirect:/ecommerce/login";
        }

        List<Order> orders = orderServicer.findByCustomer(user);

        model.addAttribute("orders", orders);

        return "OrderDetailsPage";
    }
}
