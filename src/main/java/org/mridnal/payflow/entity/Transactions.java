package org.mridnal.payflow.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    @NotBlank(message = "Sender UPI ID is required")
    @Pattern(regexp = "^[a-zA-Z0-9.-]+@[a-zA-Z]+$", message = "Invalid Sender UPI ID format")
    private String senderUpiId;

    @NotBlank(message = "Receiver UPI ID is required")
    @Pattern(regexp = "^[a-zA-Z0-9.-]+@[a-zA-Z]+$", message = "Invalid Receiver UPI ID format")
    private String receiverUpiId;

    @Positive(message = "Transaction amount must be greater than zero")
    private Double amount;

    @Size(max = 50, message = "Note cannot exceed 50 characters")
    private String note;

    @PastOrPresent(message = "Transaction date cannot be in the future")
    private LocalDateTime dateTime;

    @PrePersist
    protected void onCreate() {
        this.dateTime = LocalDateTime.now();
    }

    public Transactions() {
    }

    public Transactions(String senderUpiId, String receiverUpiId, Double amount, String note) {
        this.senderUpiId = senderUpiId;
        this.receiverUpiId = receiverUpiId;
        this.amount = amount;
        this.note = note;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public String getSenderUpiId() {
        return senderUpiId;
    }

    public void setSenderUpiId(String senderUpiId) {
        this.senderUpiId = senderUpiId;
    }

    public String getReceiverUpiId() {
        return receiverUpiId;
    }

    public void setReceiverUpiId(String receiverUpiId) {
        this.receiverUpiId = receiverUpiId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public LocalDateTime getDateTime() { return dateTime; }

    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    @Override
    public String toString(){
        String message = "";
        message += "Transaction Id: " + this.transactionId + "\n";
        message += "Sender Upi Id: " + senderUpiId + "\n";
        message += "Receiver Upi Id: " + receiverUpiId + "\n";
        message += "Amount: " + amount + "\n";
        message += "Note: " + note;
        message += "Date: " + dateTime;
        return message;
    }
}
