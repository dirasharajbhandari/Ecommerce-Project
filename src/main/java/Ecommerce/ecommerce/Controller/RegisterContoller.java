package Ecommerce.ecommerce.Controller;

import Ecommerce.ecommerce.Entity.Admin;
import Ecommerce.ecommerce.Entity.RegisterUser;
import Ecommerce.ecommerce.Servicer.AdminServicer;
import Ecommerce.ecommerce.Servicer.UserServicer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ecommerce")
public class RegisterContoller {

    @Autowired
    UserServicer userServicer;

    @GetMapping("/register")
    public String registerpage(Model model)
    {
        model.addAttribute("register",new RegisterUser());
        return "RegisterPage";
    }

    @PostMapping("/register")
    public String saveall(@ModelAttribute RegisterUser registerUser)
    {
        userServicer.save(registerUser);
        return "redirect:/ecommerce/login";
    }

}


