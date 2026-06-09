package org.mridnal.payflow.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private String senderUpiId;
    private String receiverUpiId;
    private double amount;
    private String note;
    private LocalDateTime dateTime;

    public Transactions() {
    }

    public Transactions(String senderUpiId, String receiverUpiId, double amount, String note) {
        this.senderUpiId = senderUpiId;
        this.receiverUpiId = receiverUpiId;
        this.amount = amount;
        this.note = note;
        this.dateTime = LocalDateTime.now();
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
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
