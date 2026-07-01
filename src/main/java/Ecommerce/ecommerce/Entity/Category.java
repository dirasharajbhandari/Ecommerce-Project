package Ecommerce.ecommerce.Entity;
import java.util.List;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "category")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "category_id")
    private Long category_id;

    @OneToMany(mappedBy = "category")
    private List<Product> products;

    @Column(name = "category_name", nullable = false)
    private String category_name;

    @Column(name = "category_description")
    private String category_description;
}