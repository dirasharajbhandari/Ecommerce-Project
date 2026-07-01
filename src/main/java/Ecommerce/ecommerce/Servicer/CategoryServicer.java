package Ecommerce.ecommerce.Servicer;

import Ecommerce.ecommerce.Entity.Category;
import Ecommerce.ecommerce.Repo.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServicer {

    @Autowired
    CategoryRepo categoryRepo;
    public void save(Category category)
    {
        categoryRepo.save(category);
    }

    public List<Category> getAllCategory()
    {
        return categoryRepo.findAll();
    }
    public Category getCategoryById(Long categoryId) {
        return categoryRepo.findById(categoryId)
                .orElse(null);
    }
}
