package org.example.springbootcart.repo;

import org.example.springbootcart.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

    Optional<Object> findByEmail(String email);

    Optional<Object> findByPhone(String phone);
}
