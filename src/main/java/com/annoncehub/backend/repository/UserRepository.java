package com.annoncehub.backend.repository;


import com.annoncehub.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Utile pour vérifier si l'email existe déjà ou pour le login
    Optional<User> findByEmail(String email);
}
