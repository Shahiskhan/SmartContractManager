package com.scm.scms.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.scm.scms.entities.User;
import com.scm.scms.helpers.AppContent;
import com.scm.scms.helpers.ResourceNotFoundException;
import com.scm.scms.repositories.UserReposiotry;
import com.scm.scms.services.UserServices;

import ch.qos.logback.classic.Logger;

@Service
public class UserServiceImp implements UserServices{

   @Autowired
   private UserReposiotry userRepo;
@Autowired
 private PasswordEncoder  passwordEncoder;


  private Logger logger = (Logger) LoggerFactory.getLogger( this.getClass() );

    @Override
    public void deleteUser(String id) {
     User user= userRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("not found user"));
     userRepo.delete(user);   
    }

    @Override
    public List<User> getAllUser() {
        
        return userRepo.findAll();
    }

    @Override
    public Optional<User> getUserById(String id) {
        // TODO Auto-generated method stub
        return userRepo.findById(id);
    }

    @Override
    public boolean isUserExist(String id) {
            User user=  userRepo.findById(id).orElseThrow(null);
        return user != null ? true : false;
    }

    @Override
    public boolean isUserExistByEmail(String email) {
       User user=  userRepo.findByEmail(email).orElseThrow(null);

        return user!=null ? true:false ;
    }


    @Override
    public User saveUser(User user) {
      String userId=UUID.randomUUID().toString();
      user.setUserId(userId);

      user.setPassword(passwordEncoder.encode(user.getPassword()));

user.setRolelist(List.of(AppContent.userRole));

        return userRepo.save(user);
    }


    @Override
    public Optional<User> updateUser(User user) {
  User user2=  userRepo.findById(user.getUserId()).orElseThrow(()-> new ResourceNotFoundException("User not found"));
       user2.setName(user.getName());
       user2.setEmail(user.getEmail());
       user2.setPassword(user.getPassword());
       user2.setAbout(user.getAbout());
       user2.setPhoneNumber(user.getPhoneNumber());
       user2.setProfilLink(user.getProfilLink());
       user2.setEnabled(user.isEnabled());
       user2.setProvider(user.getProvider());
       user2.setProviderUserId(user.getProviderUserId());
       user2.setEmailVerified(user.isEmailVerified());
       
      User save= userRepo.save(user2);
  
  return Optional.ofNullable(save);
    }

    @Override
    public User getUserByEmail(String email) {

     return userRepo.findByEmail(email).orElse(null);
    }
}