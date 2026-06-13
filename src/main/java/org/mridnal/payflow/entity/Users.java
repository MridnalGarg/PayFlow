package org.mridnal.payflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "users")
public class Users {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long userId;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message = "UPI ID cannot be blank")
    @Pattern(regexp = "^[a-zA-Z0-9.-]+@[a-zA-Z]+$", message = "Invalid UPI ID format (expected format: username@bank)")
    @Column(unique = true) // Ensures database-level uniqueness for UPI IDs
    private String upiId;

    @NotBlank(message = "Phone number cannot be blank")
    // Validates standard 10-digit Indian phone numbers (optionally prefixed with 00)
    @Pattern(regexp = "^(?:091?)?[6-9]\\d{9}$", message = "Invalid phone number format")
    @Column(unique = true) // Ensures database-level uniqueness for phone numbers
    private String phoneNumber;

    @PositiveOrZero(message = "Balance cannot be negative")
    private Double balance;

    // Constructors
    public Users() {
    }

    public Users(String name, String upiId, String phoneNumber, Double balance) {
        this.name = name;
        this.upiId = upiId;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
