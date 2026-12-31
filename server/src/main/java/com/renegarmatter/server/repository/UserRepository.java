package com.renegarmatter.server.repository;

import com.renegarmatter.server.model.Role;
import com.renegarmatter.server.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByUsername(String name);
    Optional<User> findByUsername(String username);
    boolean existsByRolesContaining(Role role);
}
