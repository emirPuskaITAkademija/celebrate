package com.academy.celebrate.application.ejb.user;

import com.academy.celebrate.application.servlet.user.register.RegistrationModel;
import jakarta.ejb.Local;

import java.util.List;

@Local
public interface UserServiceLocal {

    void create(User user);

    void edit(User user);

    void delete(User user);

    User find(Object id);

    List<User> findAll();

    User register(RegistrationModel registrationModel);

    User login(String username, String plainPassword);
}
