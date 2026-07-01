package Ecommerce.ecommerce.Controller;

import Ecommerce.ecommerce.Entity.Category;
import Ecommerce.ecommerce.Entity.Product;
import Ecommerce.ecommerce.Servicer.CategoryServicer;
import Ecommerce.ecommerce.Servicer.ProductServicer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/ecommerce")
public class ProductController {

    @Autowired
    ProductServicer productServicer;
    @Autowired
    CategoryServicer categoryServicer;

//    @GetMapping("/product")
//    public String product()
//    {
//        return "ProductDetail";
//    }

    @GetMapping("/product")
    public String getAllCategory(Model model) {
        List<Category> categories = categoryServicer.getAllCategory();

        System.out.println("Categories: " + categories.size());

        model.addAttribute("categoryList", categories);

        return "ProductDetail";

    }

    @PostMapping("/product")
    public String addproduct(@ModelAttribute Product product,   @RequestParam("category_id") Long categoryId,   @RequestParam("image") MultipartFile image ) throws IOException {


        Category category = categoryServicer.getCategoryById(categoryId);

        product.setCategory(category);

        productServicer.addproduct(product,image);
        return "redirect:/ecommerce/adminhome";
    }

//    @GetMapping("/product/{id}")
//    public List<Product> getproduct(@PathVariable int id)
//    {
//
//    }
}
