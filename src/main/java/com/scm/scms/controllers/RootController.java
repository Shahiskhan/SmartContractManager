package com.scm.scms.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.scm.scms.entities.User;
import com.scm.scms.helpers.Helpers;
import com.scm.scms.services.UserServices;

@ControllerAdvice
public class RootController {

    @Autowired
    private UserServices userServices;

    @ModelAttribute
    public void addLogedinUserInformation(Model model ,Authentication authentication){
 
        if(authentication==null){
            return;
        }
        //System.out.println("add log in user information  using root class");
        String username =Helpers.getEmailOfLoggedinUser(authentication);

        User user= userServices.getUserByEmail(username);
  //System.out.println(user);
         
       //     System.out.println(user.getEmail());
           // System.out.println(user.getName());
            model.addAttribute("logedinuser", user);
          
      
    }


}
