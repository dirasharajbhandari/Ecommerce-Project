package Ecommerce.ecommerce.Servicer;

import Ecommerce.ecommerce.Entity.Product;
import Ecommerce.ecommerce.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductServicer {

    @Autowired
    ProductRepo productRepo;

    public void addproduct(Product product, MultipartFile image) throws IOException {
        product.setProduct_image(image.getOriginalFilename());
        product.setImage_type(image.getContentType());
        product.setImage_data(image.getBytes());
        productRepo.save(product);
    }

    public List<Product> getallproduct() {
        return productRepo.findAll();
    }

    public Product getProductById(Long id) {
        return productRepo.findById(id).orElse(null);
    }

    public List<Product> getFilterproduct(String category, String maxPrice) {
        return productRepo.filterProducts(category, maxPrice);
    }
}
