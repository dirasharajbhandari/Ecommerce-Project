package Ecommerce.ecommerce.Servicer;

import java.time.LocalDateTime;
import Ecommerce.ecommerce.Entity.*;
import Ecommerce.ecommerce.Repo.CartItemRepo;
import Ecommerce.ecommerce.Repo.OrderItemRepo;
import Ecommerce.ecommerce.Repo.OrderRepo;
import Ecommerce.ecommerce.Repo.PaymentRepo;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderServicer {

    @Autowired
    CartItemRepo cartItemRepo;

    @Autowired
    OrderRepo orderRepo;

    @Autowired
    OrderItemRepo orderItemRepo;
    @Autowired
    PaymentRepo paymentRepo;

//check this
    @Transactional
    public Order createOrder(List<Long> selectedItems, RegisterUser user) {

        double total =0.0;

        for(long id : selectedItems)
        {
            CartItem cartItem = cartItemRepo.findById(id).orElse(null);

            if(cartItem != null)
            {
                double price = cartItem.getProduct_id().getProduct_price();
                int quantity = cartItem.getCart_quantity();

                total += price * quantity;
            }
        }

        Order order = new Order();
        order.setCustomer(user);
        order.setOrder_date(LocalDateTime.now());
        order.setOrder_totalAmount(total);
        order.setOrder_status(OrderStatus.valueOf("PENDING"));
        order = orderRepo.save(order);


        // create order items
        for (Long id : selectedItems) {
            CartItem ci = cartItemRepo.findById(id).orElse(null);
            if (ci == null) continue;
            Order_Item order_item = new Order_Item();
            order_item.setOrder(order);
            order_item.setOrder_price(ci.getProduct_id().getProduct_price());
            order_item.setOrder_quantity(ci.getCart_quantity());
            order_item.setProduct_id(ci.getProduct_id());
            orderItemRepo.save(order_item);
        }

        return order;
    }

    public List<Order> findByCustomer(RegisterUser customer)
    {
        return orderRepo.findByCustomer(customer);
    }

    public Order saveOrder(Order order) {
        return orderRepo.save(order);
    }
}
