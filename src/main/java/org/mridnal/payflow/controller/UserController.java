package org.mridnal.payflow.controller;

import org.mridnal.payflow.entity.Users;
import org.mridnal.payflow.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping
    public ResponseEntity<Users> createUser(@RequestBody Users user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
    }

    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
    }

    @GetMapping("/{upiId}")
    public ResponseEntity<Optional<Users>> getUserByUpiId(@PathVariable String upiId) {
        return ResponseEntity.ok(userService.getUserByUpiId(upiId));
    }

    @GetMapping("?phoneNumber={phoneNumber}")
    public ResponseEntity<Optional<Users>> getUsersByPhoneNumber(@RequestParam String phoneNumber) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserByPhoneNumber(phoneNumber));
    }

    @PutMapping
    public ResponseEntity<Users> updateUser(@RequestBody Users users) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(users));
    }

    @DeleteMapping
    public ResponseEntity<String> deleteUser(@RequestBody Users users) {
        boolean isDeleted = false;
        try {
            userService.deleteUser(users);
            isDeleted = true;
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("User has been deleted.");
    }

}
