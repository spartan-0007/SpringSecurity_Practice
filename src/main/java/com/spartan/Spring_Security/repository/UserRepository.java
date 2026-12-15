package com.spartan.Spring_Security.repository;

import com.spartan.Spring_Security.entity.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {


    @EntityGraph(attributePaths="roles")
    Optional<User> findByUsername(String username);
}
