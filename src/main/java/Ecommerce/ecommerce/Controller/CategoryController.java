    package Ecommerce.ecommerce.Controller;

    import Ecommerce.ecommerce.Entity.Category;
    import Ecommerce.ecommerce.Servicer.CategoryServicer;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.ModelAttribute;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestMapping;

    import java.util.List;


    @Controller
    @RequestMapping("/ecommerce")
    public class CategoryController {
        @Autowired
        CategoryServicer categoryServicer;

        @GetMapping("/admincategory")
        public String admincategory()
        {
            return "CategoryDetails";
        }

        @PostMapping("/admincategory")
        public String save(@ModelAttribute Category category)
        {
            categoryServicer.save(category);
            return "redirect:/ecommerce/admincategory";
        }

    }
