package com.scm.scms.services;
import java.util.List;
import java.util.Optional;

import com.scm.scms.entities.User;

public interface UserServices {

    User saveUser(User user);

   Optional<User> getUserById(String id);

    Optional<User> updateUser(User user);

    void deleteUser(String id);

   boolean isUserExist(String id);

   boolean isUserExistByEmail(String email);
   
   List<User> getAllUser();

   User getUserByEmail(String email);
}
