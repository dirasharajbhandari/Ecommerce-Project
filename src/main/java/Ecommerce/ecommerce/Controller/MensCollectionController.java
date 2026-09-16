package Ecommerce.ecommerce.Controller;

import Ecommerce.ecommerce.Entity.Product;
import Ecommerce.ecommerce.Servicer.ProductServicer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/ecommerce")
public class MensCollectionController {

    @Autowired
    ProductServicer productServicer;
    @GetMapping("/mens")
    public String menspage(Model model,
                           @RequestParam(required = false) String category,
                           @RequestParam(required = false) String maxPrice)
    {
        List<Product> product;
        if(category == null && maxPrice == null)
        {
           product = productServicer.getallproduct();
        }
        else
        {
            product = productServicer.getFilterproduct(category, maxPrice);
        }

        model.addAttribute("products",product);
        return "MensCollection";
    }
    @GetMapping("/mens/details/{id}")
    public String mensdetails(@PathVariable Long id, Model model)
    {
        Product product = productServicer.getProductById(id);

        System.out.println(product);

        if (product == null) {
            return "redirect:/ecommerce/mens";
        }

        model.addAttribute("product",product);
        return "MensDetails";
    }



}
