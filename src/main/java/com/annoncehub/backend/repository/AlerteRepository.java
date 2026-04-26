package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.Alerte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlerteRepository extends JpaRepository<Alerte, Long> {
    List<Alerte> findByUserId(Long userId);
    @Query("SELECT SUM(a.vues) FROM Annonce a")
    Long sumAllViews();
}
