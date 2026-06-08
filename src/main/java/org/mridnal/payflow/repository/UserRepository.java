package org.mridnal.payflow.repository;

import org.mridnal.payflow.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByUpiId(String upiId);
    Optional<Users> findByPhoneNumber(String phoneNumber);
}
