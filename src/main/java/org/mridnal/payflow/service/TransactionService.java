package org.mridnal.payflow.service;

import org.mridnal.payflow.entity.Transactions;
import org.mridnal.payflow.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    TransactionRepository transactionRepository;

    public Transactions createTransaction(Transactions transaction) {
        return transactionRepository.save(transaction);
    }

    public Optional<Transactions> findTransactionById(Long transactionId) {
        return transactionRepository.findByTransactionId(transactionId);
    }

    public List<Transactions> findAllTransactionsBySenderUpiId(String upiId) {
        return transactionRepository.findAllBySenderUpiId(upiId);
    }

    public List<Transactions> findAllTransactionsByReceiverUpiId(String upiId) {
        return transactionRepository.findAllByReceiverUpiId(upiId);
    }

}
