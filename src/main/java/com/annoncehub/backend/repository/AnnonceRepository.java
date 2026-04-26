package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.Annonce;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnnonceRepository extends JpaRepository<Annonce, Long> {
    // Permet de chercher par titre sur n'importe quel type d'annonce
    List<Annonce> findByTitreContainingIgnoreCase(String titre);
    @Query("SELECT SUM(a.vues) FROM Annonce a")
    Long sumAllViews();

}
