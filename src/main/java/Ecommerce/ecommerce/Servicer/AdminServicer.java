package Ecommerce.ecommerce.Servicer;

import Ecommerce.ecommerce.Entity.Admin;
import Ecommerce.ecommerce.Repo.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServicer {

    @Autowired
    AdminRepo adminRepo;

    public void save(Admin admin)
    {
        adminRepo.save(admin);
    }
    public Admin login(String adminemail, String adminpassword)
    {
        Admin admin = adminRepo.findByadminemail(adminemail);

        if(admin != null && admin.getAdminpass().equals(adminpassword))
        {
           return admin;
        }
        return null;
    }

}
