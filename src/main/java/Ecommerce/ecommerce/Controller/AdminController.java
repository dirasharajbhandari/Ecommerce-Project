package Ecommerce.ecommerce.Controller;

import Ecommerce.ecommerce.Entity.Admin;
import Ecommerce.ecommerce.Entity.Product;
import Ecommerce.ecommerce.Servicer.AdminServicer;
import Ecommerce.ecommerce.Servicer.ProductServicer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/ecommerce")
public class AdminController {

    @Autowired
    AdminServicer adminServicer;

    @Autowired
    ProductServicer productServicer;
    @GetMapping("/adminregister")
    public String adminregister(Model model)
    {
        model.addAttribute("admin",new Admin());
        return "AdminRegister";
    }
    @PostMapping("/adminregister")
    public String saveall(@ModelAttribute Admin admin )
    {
        adminServicer.save(admin);
        return "redirect:/ecommerce/adminlogin";
    }
//    for login page of admin

    @GetMapping("/adminlogin")
    public String loginpage()
    {
        return "AdminLogin";
    }

    @PostMapping("/adminlogin")
    public String login(@RequestParam String adminemail,
                        @RequestParam String adminpassword,
                        Model model)
    {
        Admin admin = adminServicer.login(adminemail,adminpassword);
        if(admin != null)
        {
            model.addAttribute("admin",admin);
            return "redirect:/ecommerce/adminhome";
        }
        else
        {
            model.addAttribute("error","invalid user name or password");
            return "/AdminLogin";
        }
    }

    @GetMapping("/adminhome")
    public String adminhome(Model model)
    {
        List<Product> product = productServicer.getallproduct();
        model.addAttribute("products",product);
        return "AdminHomePage";
    }

    @GetMapping("/adminhome/image/{id}")
    @ResponseBody
    public ResponseEntity<byte[]> getproductimage(@PathVariable Long id) {

        Product product = productServicer.getProductById(id);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(product.getImage_type()))
                .body(product.getImage_data());
    }
    //admin homepage




}
