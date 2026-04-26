package com.annoncehub.backend.repository;

import com.annoncehub.backend.entity.AnnonceImmobilier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;





@Repository
public interface AnnonceImmobilierRepository extends JpaRepository<AnnonceImmobilier, Long> {

    // 1. Recherche par ville (insensible à la casse)
    List<AnnonceImmobilier> findByVilleContainingIgnoreCase(String ville);

    // 2. Recherche par type de transaction (Vente / Location)
    List<AnnonceImmobilier> findByTypeTransaction(String typeTransaction);

    // 3. Recherche par nombre de chambres exact
    List<AnnonceImmobilier> findByNombreChambres(Integer nombreChambres);

    // 4. Votre méthode initiale (Ville + Surface min)
    List<AnnonceImmobilier> findByVilleAndSurfaceGreaterThanEqual(String ville, Double surface);
}
