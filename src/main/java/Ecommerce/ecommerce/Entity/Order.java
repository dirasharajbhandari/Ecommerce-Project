package Ecommerce.ecommerce.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long order_id;

    // FK → Customer table (using RegisterUser as customer)
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private RegisterUser customer;

    @Column(name = "order_date")
    private LocalDateTime order_date;

    @Column(name = "order_totalamount")
    private Double order_totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "order_status")
    private OrderStatus order_status;


}