package com.scm.scms.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.scm.scms.entities.User;
import com.scm.scms.forms.UserForm;
import com.scm.scms.helpers.Message;
import com.scm.scms.helpers.MessageType;
import com.scm.scms.services.UserServices;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class PageController {

@Autowired
   private UserServices userServices;

   @GetMapping("/")
   public String index(){
    return "redirect:/home";
   }

    @RequestMapping("/home")
    public String home(Model m){
        m.addAttribute("name","shahiskhan");
        m.addAttribute("youtube","khan's");
        m.addAttribute("github", "https://youtu.be/3p__WB2Kuls?list=PL0zysOflRCemNS641tpw66bcaFylyIGsA");
        System.out.println("hello this is the home");
        return "home";
    }
 



    @RequestMapping("/about")
    public String about(Model m) {
        System.out.println("about page loading ");
        m.addAttribute("isLogin",false);
        return "about";
    }




    @RequestMapping("/services")
    public String services() {
        System.out.println("about page loading ");
        return "services";
    }




    @RequestMapping("contact")
    public String contact() {
        return new String("contact");
    }



    @RequestMapping("/register")
    public String register(Model m) {

    UserForm userForm=new UserForm();
    // userForm.setName("shahiskhan");
     System.out.println(userForm.getName());
   m.addAttribute("userform", userForm ) ;

        System.out.println("register page loading ");
        return "register";

    }



    @RequestMapping("/login")
    public String login() {
        System.out.println("about page loading ");
        return "login";
    }
    

    @RequestMapping(value="/do-register",method = RequestMethod.POST)
    public String processRegister(@Valid @ModelAttribute UserForm userform , BindingResult rBindingResult, HttpSession session) {

        System.out.println(userform);

        if (rBindingResult.hasErrors())
        {
            System.out.println(rBindingResult);
            return "register";
        }

        
      
        
        // User user = User.builder()
        // .name(userForm.getName())
        // .email(userForm.getEmail())
        // .password(userForm.getPassword())
        // .about(userForm.getAbout())
        // .phoneNumber(userForm.getPhoneNumber())
        // .profilLink("hdsvk vdsv dvdsv  dsbkvsdvbsk")
        // .build();
        User user=new User();
        user.setName(userform.getName());
        user.setEmail(userform.getEmail());
        user.setPassword(userform.getPassword());
        user.setAbout(userform.getAbout());
        user.setPhoneNumber(userform.getPhoneNumber());
        user.setProfilLink("/shahgi");


        userServices.saveUser(user);

   
    Message message = Message.builder()
    .content("Registration successful")
    .type(MessageType.blue)
    .build();
        session.setAttribute("message",message );

        System.out.println(user);
        System.out.println("do register page ");

        return  "redirect:/register";
    }
    

}
