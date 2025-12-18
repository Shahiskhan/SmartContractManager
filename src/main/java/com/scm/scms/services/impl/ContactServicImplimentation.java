package com.scm.scms.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.scm.scms.entities.Contact;
import com.scm.scms.helpers.ResourceNotFoundException;
import com.scm.scms.repositories.ContactRepo;
import com.scm.scms.services.ContactService;


@Service
public class ContactServicImplimentation implements ContactService{


    @Autowired
    ContactRepo contactRepo;


    @Override
    public Contact saveContact(Contact contact) {
       String coontactId =UUID.randomUUID().toString();
        contact.setId(coontactId);
        return  contactRepo.save(contact);
    }

    @Override
    public Contact updateContact(Contact contact) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateContact'");
    }

    @Override
    public List<Contact> getAllcontact() {
   return contactRepo.findAll();
    }

    @Override
    public Contact getByIdContact(String id) {
      
     return   contactRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("contact not found with given id"));
    }

    @Override
    public void deleteContact(String id) {
       contactRepo.deleteById(id);
    }

    @Override
    public List<Contact> searchContact(String name, String email, String phoneNumber) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'searchContact'");
    }

    @Override
    public List<Contact> getByUserIdCOntact(String userId) {
     return contactRepo.findByUserId(userId);
    }

}
