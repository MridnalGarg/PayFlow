package org.mridnal.payflow.repository;

import org.mridnal.payflow.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transactions, Long> {
    Optional<Transactions> findByTransactionId(Long transactionId);
    List<Transactions> findAllBySenderUpiId(String upiId);
    List<Transactions> findAllByReceiverUpiId(String upiId);
}
