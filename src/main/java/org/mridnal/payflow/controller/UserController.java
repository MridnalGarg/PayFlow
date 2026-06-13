package org.mridnal.payflow.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.PositiveOrZero;
import org.mridnal.payflow.entity.Users;
import org.mridnal.payflow.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping
    public ResponseEntity<Users> registerUser(@Valid @RequestBody Users user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(user));
    }

    @GetMapping
    public ResponseEntity<List<Users>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Users> getUserByUserId(@PathVariable Long userId) {
        return userService.findUserByUserId(userId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/upi/{upiId}")
    public ResponseEntity<Users> getByUpiId(@PathVariable String upiId) {
        return userService.findByUpiId(upiId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/above")
    public ResponseEntity<List<Users>> getUsersAboveAmount(@RequestParam @PositiveOrZero Double amount) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUsersAboveAmount(amount));
    }

}
