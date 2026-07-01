package Ecommerce.ecommerce.Controller;

import Ecommerce.ecommerce.Entity.RegisterUser;
import Ecommerce.ecommerce.Servicer.UserServicer;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ecommerce")
public class LoginController {

    @Autowired
    UserServicer userServicer;
    @GetMapping("/login")
    public String loginpage()
    {
        return "LoginPage";
    }

    //@RequestParam String password
    //Takes the password from the form/request

    //Model model
    //A container to send data from controller → frontend (HTML page)
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
    HttpSession session
    , Model model)
    {
        RegisterUser user=userServicer.login(email,password);
        if(user != null)
        {
            //model.addAttribute("user", user);
            //Sends user data to the frontend (home page)
            //So in HTML you can use:${user.name}
            session.setAttribute("loggedInUser", user);
            return "redirect:/ecommerce/home";
        }
        else
        {
            model.addAttribute("error","Invalid username or password");
            System.out.println("Invalid user or password");
            return "LoginPage";
        }
    }
}
