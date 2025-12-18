package com.scm.scms.controllers;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.scm.scms.entities.Contact;
import com.scm.scms.entities.User;
import com.scm.scms.forms.ContactForm;
import com.scm.scms.helpers.Helpers;
import com.scm.scms.helpers.Message;
import com.scm.scms.helpers.MessageType;
import com.scm.scms.services.ContactService;
import com.scm.scms.services.ImageService;
import com.scm.scms.services.UserServices;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@Controller
@RequestMapping("/user/contacts")
public class ContactController {
         @Autowired
         ContactService contactService;

 @Autowired
private ImageService imageService;

         @Autowired
         UserServices userServices;

         Logger logger=LoggerFactory.getLogger(ContactController.class);
      
    @RequestMapping("/add")
    public String addContactview(Model model){
        ContactForm contactform=new ContactForm();
        contactform.setFavurite(true);
        model.addAttribute("contactForm",contactform);
        return "user/add_contact";
    }

    @RequestMapping(value="/add",method=RequestMethod.POST)
    public String saveContact(@Valid @ModelAttribute ContactForm contactform ,BindingResult bindingResult,
     Authentication authentication , HttpSession httpSession){

        System.out.println("contact form inform information");

if(bindingResult.hasErrors()){
    httpSession.setAttribute("message",
     Message.builder()
    .content("please correct the information")
    .type(MessageType.red)
    .build());
    return "user/add_contact";
}

 String filename=UUID.randomUUID().toString();
logger.info("file information :{}",contactform.getContactimage().getOriginalFilename());

String fileURL=imageService.uploadImage(contactform.getContactimage(),filename);



       String username=Helpers.getEmailOfLoggedinUser(authentication);
       User user=userServices.getUserByEmail(username);

Contact contact=new Contact();
contact.setName(contactform.getName());
contact.setEmail(contactform.getEmail());
contact.setPhoneNumber(contactform.getPhoneNumber());
contact.setAddress(contactform.getAddress());
contact.setDescription(contactform.getDescription());
contact.setFavurite(contactform.isFavurite());
contact.setLinkedInLink(contactform.getLinkedInLink());
contact.setWebsiteLink(contactform.getWebsiteLink());
contact.setUser(user);
contact.setProfilepic(fileURL);
contact.setCloudinaryPublicId(filename);

contactService.saveContact(contact);


httpSession.setAttribute("message",
Message.builder()
.content("You have succesfully added a new contact")
.type(MessageType.green)
.build());

        
        return "redirect:/user/contacts/add";
    }


}
