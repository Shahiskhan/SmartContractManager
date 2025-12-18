package com.scm.scms.controllers;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.scms.services.UserServices;




@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
private UserServices userServices;

    Logger logger=LoggerFactory.getLogger(UserController.class);
    //user dashboard
    @RequestMapping("/dashboard")
    public String dashboard() {
        return  "user/dashboard";
    }


    
    
    // user profile page
    @RequestMapping("profile")
    public String profile() {
        // Model model ,Authentication authentication
    //     String username =Helpers.getEmailOfLoggedinUser(authentication);

    //   User user= userServices.getUserByEmail(username);

    //    System.out.println(user.getEmail());
    //    System.out.println(user.getName());
    //    model.addAttribute("logedinuser", user);

        return  "user/profile";
    }
    // user ADD contact page

     // user VIEW contact
     
      // user EDDIT contact page

       // user DELETE contact page

        // user SARCH contact page
}
