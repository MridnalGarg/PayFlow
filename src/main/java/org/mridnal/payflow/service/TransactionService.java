package org.mridnal.payflow.service;

import org.mridnal.payflow.entity.Transactions;
import org.mridnal.payflow.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    TransactionRepository transactionRepository;

    public Transactions sendMoney(Transactions transaction) {
        return transactionRepository.save(transaction);
    }

}
