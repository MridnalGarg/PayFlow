package org.mridnal.payflow.service;

import org.mridnal.payflow.entity.Users;
import org.mridnal.payflow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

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
