package org.mridnal.payflow.service;

import org.mridnal.payflow.entity.Users;
import org.mridnal.payflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    /*
     * How does Autowire annotation work?
     * 1. Spring's Inversion of Control (IoC) Container scans the classpath and creates instances of classes annotated with @Component, @Service, etc.
     * 2. When the container encounters this @Autowired field (or constructor/setter), it triggers a BeanPostProcessor.
     * 3. The processor searches the ApplicationContext for a registered bean that matches the type of this dependency.
     * 4. Once found, Spring uses Reflection to inject/wire the requested dependency directly into this field at runtime, bypassing the need for a 'new' keyword.
     */

    @Autowired
    UserRepository userRepository;

    public Users createUser(Users user) {
        return userRepository.save(user);
    }

    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<Users> findUserByUserId(Long userId) {
        return userRepository.findById(userId);
    }

    public Optional<Users> findByUpiId(String upiId) {
        return userRepository.findByUpiId(upiId);
    }

    public List<Users> getUsersAboveAmount(double amount) {
        return userRepository.findUsersAboveAmount(amount);
    }
}
