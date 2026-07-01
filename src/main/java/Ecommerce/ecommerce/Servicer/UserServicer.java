package Ecommerce.ecommerce.Servicer;

import Ecommerce.ecommerce.Entity.RegisterUser;
import Ecommerce.ecommerce.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServicer {

    @Autowired
    UserRepo userRepo;
    public RegisterUser save(RegisterUser registerUser)
    {
       return userRepo.save(registerUser);
    }
    public RegisterUser login(String email,String password)
    {
        RegisterUser user = userRepo.findByregisteremail(email);

        if(user != null && user.getRegisterpass().equals(password))
        {
            //This sends the entire user object back to the caller.
            return user;
        }
        return null;
    }
}
