package Ecommerce.ecommerce.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ecommerce")
public class HomeController{

    @GetMapping
    public String homepage() {

        return "HomePage";
    }
    @GetMapping("/home")
    public String homeloginpage()
    {
        return "HomePageAfterLogin";
    }





}
