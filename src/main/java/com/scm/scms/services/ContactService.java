package com.scm.scms.services;
import java.util.List;

import com.scm.scms.entities.Contact;



public interface ContactService {

public Contact saveContact(Contact contact);

public Contact updateContact(Contact contact);

public List<Contact> getAllcontact();

public Contact getByIdContact(String id);

public void deleteContact(String id);

public List<Contact> searchContact(String  name , String email , String phoneNumber);

List<Contact> getByUserIdCOntact(String userId);


}
