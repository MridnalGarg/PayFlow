package org.mridnal.payflow.controller;

import jakarta.validation.Valid;
import org.mridnal.payflow.entity.Transactions;
import org.mridnal.payflow.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
    @Autowired
    TransactionService transactionService;

    @PostMapping("/send")
    public ResponseEntity<Transactions> sendMoney(@Valid @RequestBody Transactions transaction) {
        return ResponseEntity.ok(transactionService.sendMoney(transaction));
    }

}
