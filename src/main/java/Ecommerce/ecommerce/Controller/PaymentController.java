package Ecommerce.ecommerce.Controller;

import Ecommerce.ecommerce.Entity.*;
import Ecommerce.ecommerce.Repo.CartItemRepo;
import Ecommerce.ecommerce.Repo.PaymentRepo;
import Ecommerce.ecommerce.Servicer.OrderServicer;
import Ecommerce.ecommerce.Servicer.ProductServicer;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/ecommerce")
public class PaymentController {

    @Autowired
    ProductServicer productServicer;
    @Autowired
    OrderServicer orderServicer;
    @Autowired
    PaymentRepo paymentRepo;
    @Autowired
    CartItemRepo cartItemRepository;

    @GetMapping("/payment/{id}")
    public String paymentPage(
            @PathVariable Long id,
            @RequestParam(defaultValue = "1") int quantity,
            Model model) {

        Product product = productServicer.getProductById(id);

        double total = product.getProduct_price() * quantity;

        model.addAttribute("product", product);
        model.addAttribute("quantity", quantity);
        model.addAttribute("total", total);

        return "BuyNow";
    }

    @PostMapping("/buy-now/process")
    public String processBuyNow(
            @RequestParam Long productId,
            @RequestParam int quantity,
            @RequestParam(required = false) String paymentMethod,
            HttpSession session,
            Model model) {

        RegisterUser user =
                (RegisterUser) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/ecommerce/login";
        }

        Product product = productServicer.getProductById(productId);

        if (product == null) {
            return "redirect:/ecommerce";
        }

        if (quantity <= 0) {
            quantity = 1;
        }

        double totalAmount =
                product.getProduct_price() * quantity;

        // -----------------------------------
        // CREATE ORDER
        // -----------------------------------

        Order order = new Order();

        order.setOrder_totalAmount(totalAmount);
        order.setCustomer(user);   // <-- THIS IS THE IMPORTANT LINE

        order = orderServicer.saveOrder(order);


        // -----------------------------------
        // CREATE PAYMENT
        // -----------------------------------

        Payment payment = new Payment();

        payment.setOrder(order);
        payment.setPayment_date(LocalDateTime.now());
        payment.setPayment_amount(totalAmount);
        payment.setPayment_method(
                paymentMethod == null ? "UNSPECIFIED" : paymentMethod
        );
        payment.setPayment_status("COMPLETED");

        paymentRepo.save(payment);


        // -----------------------------------
        // SEND DATA TO ORDER CONFIRM PAGE
        // -----------------------------------

        model.addAttribute("payment", payment);
        model.addAttribute("product", product);
        model.addAttribute("quantity", quantity);

        // Buy Now doesn't have CartItems
        model.addAttribute("selectedItems", List.of());

        return "OrderConfirm";
    }

    @PostMapping("/payment/process")
    public String processPayment(
            @RequestParam(name="selectedItems") List<Long> selectedItems,
            @RequestParam(name="paymentMethod", required=false) String paymentMethod,
            HttpSession session,
            Model model)
    {
        RegisterUser user = (RegisterUser) session.getAttribute("loggedInUser");
        if (user == null) return "redirect:/ecommerce/login";

        // Create order (must return saved order with id)
        Order order = (Order) session.getAttribute("currentOrder");

        // Build and save payment record
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPayment_date(LocalDateTime.now());
        payment.setPayment_amount(order.getOrder_totalAmount());
        payment.setPayment_method(paymentMethod == null ? "UNSPECIFIED" : paymentMethod);
        payment.setPayment_status("COMPLETED"); // or INITIATED depending on flow
        paymentRepo.save(payment);

        List<CartItem> cartItems = cartItemRepository.findAllById(selectedItems);
        // Add to model for confirmation page
        model.addAttribute("selectedItems", cartItems);
        model.addAttribute("payment", payment);

        return "OrderConfirm";
    }

}
