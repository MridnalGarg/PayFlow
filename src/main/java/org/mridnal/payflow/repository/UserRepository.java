package org.mridnal.payflow.repository;

import org.mridnal.payflow.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findUserByUserId(Long userId);
    Optional<Users> findByUpiId(String upiId);

    @Query("SELECT u FROM Users u WHERE u.balance > :amount")
    List<Users> findUsersAboveAmount(@Param("amount") Double amount);
}
