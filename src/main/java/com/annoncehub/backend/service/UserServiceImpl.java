package com.annoncehub.backend.service;

import com.annoncehub.backend.dto.AlerteDTO;
import com.annoncehub.backend.dto.AnnonceDTO;
import com.annoncehub.backend.dto.ReclamationDTO;
import com.annoncehub.backend.dto.UserDTO;
import com.annoncehub.backend.entity.Alerte;
import com.annoncehub.backend.entity.Annonce;
import com.annoncehub.backend.entity.Reclamation;
import com.annoncehub.backend.entity.User;
import com.annoncehub.backend.mapper.AnnonceMapper;
import com.annoncehub.backend.repository.ReclamationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.annoncehub.backend.repository.AlerteRepository;
import com.annoncehub.backend.repository.AnnonceRepository;
import com.annoncehub.backend.repository.UserRepository;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements IUserService { // Changement ici


    @Autowired
    private AlerteRepository alerteRepository;

    @Autowired
    private AnnonceRepository annonceRepository;

    @Autowired
    private ReclamationRepository reclamationRepository;

    @Override
    public UserDTO createUser(UserDTO dto) {

        // Vérifier email unique
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email déjà utilisé");
        }

        User user = new User();
        user.setNom(dto.getNom());
        user.setEmail(dto.getEmail());
        user.setTelephone(dto.getTelephone());
        user.setMotDePasse(dto.getMotDePasse()); // ⚠️ à sécuriser (bcrypt plus tard)
        user.setRole(dto.getRole());
        user.setDateInscription(LocalDate.now());

        User saved = userRepository.save(user);

        UserDTO res = new UserDTO();
        res.setId(saved.getId());
        res.setNom(saved.getNom());
        res.setEmail(saved.getEmail());
        res.setTelephone(saved.getTelephone());
        res.setRole(saved.getRole());
        res.setMembreDepuis(saved.getDateInscription().toString());

        return res;
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        user.setNom(dto.getNom());
        user.setEmail(dto.getEmail());
        user.setTelephone(dto.getTelephone());

        // Optionnel : modifier mot de passe
        if (dto.getMotDePasse() != null && !dto.getMotDePasse().isEmpty()) {
            user.setMotDePasse(dto.getMotDePasse());
        }

        user.setRole(dto.getRole());

        User updated = userRepository.save(user);

        UserDTO res = new UserDTO();
        res.setId(updated.getId());
        res.setNom(updated.getNom());
        res.setEmail(updated.getEmail());
        res.setTelephone(updated.getTelephone());
        res.setRole(updated.getRole());
        res.setMembreDepuis(updated.getDateInscription().toString());

        return res;
    }

    @Override
    public void deposerReclamation(Long userId, ReclamationDTO dto) {
        User user = userRepository.findById(userId).orElseThrow();
        Reclamation rec = new Reclamation();
        rec.setSujet(dto.getSujet());
        rec.setMessage(dto.getMessage());
        rec.setUser(user);
        reclamationRepository.save(rec);
    }

    @Override
    public List<ReclamationDTO> getUserReclamations(Long userId) {
        return reclamationRepository.findByUserId(userId).stream()
                .map(rec -> {
                    ReclamationDTO dto = new ReclamationDTO();
                    dto.setId(rec.getId());
                    dto.setSujet(rec.getSujet());
                    dto.setMessage(rec.getMessage());
                    dto.setStatut(rec.getStatut());
                    dto.setUtilisateurNom(rec.getUser().getNom()); // Lien vers Fatima Zahra
                    dto.setDate(rec.getDateCreation().toString()); // À formater si besoin
                    return dto;
                }).collect(Collectors.toList());
    }




    @Override
    public List<AnnonceDTO> getUserAnnonces(Long userId) {
        // On récupère l'utilisateur
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // On récupère la liste des annonces qu'il a créées
        // Note : Assure-toi d'avoir une relation @OneToMany dans ton entité User
        // ou utilise le repository pour filtrer par l'ID de l'utilisateur.
        return user.getMesAnnonces().stream()
                .map(annonceMapper::toDTO)
                .collect(Collectors.toList());
    }


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AnnonceMapper annonceMapper;

    @Override
    public UserDTO getUserProfile(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setNom(user.getNom());
        dto.setEmail(user.getEmail());
        dto.setTelephone(user.getTelephone());
        dto.setMembreDepuis(user.getDateInscription().toString());
        dto.setRole(user.getRole());
        return dto;
    }

    @Override
    public List<AnnonceDTO> getUserFavoris(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        return user.getFavoris().stream()
                .map(annonceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void ajouterAnnonceAuxFavoris(Long userId, Long annonceId) {
        User user = userRepository.findById(userId).orElseThrow();
        Annonce annonce = annonceRepository.findById(annonceId).orElseThrow();
        user.getFavoris().add(annonce);
        userRepository.save(user);
    }

    @Override
    public void supprimerAnnonceDesFavoris(Long userId, Long annonceId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.getFavoris().removeIf(a -> a.getId().equals(annonceId));
        userRepository.save(user);
    }


    @Override
    public List<AlerteDTO> getUserAlertes(Long userId) {
        // On vérifie si l'utilisateur existe
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        // On récupère les alertes via le repository
        return alerteRepository.findByUserId(userId).stream()
                .map(alerte -> {
                    AlerteDTO dto = new AlerteDTO();
                    dto.setId(alerte.getId());
                    dto.setCategorie(alerte.getCategorie());
                    dto.setType(alerte.getType());
                    dto.setVille(alerte.getVille());
                    dto.setPrix(alerte.getPrixMax());

                    // Transformation de la String "villa,casablanca" en List pour les badges React
                    if (alerte.getMotsCles() != null && !alerte.getMotsCles().isEmpty()) {
                        dto.setMotsCles(Arrays.asList(alerte.getMotsCles().split(",")));
                    }

                    if (alerte.getDateCreation() != null) {
                        dto.setDateCreation(alerte.getDateCreation().toString());
                    }
                    return dto;
                }).collect(Collectors.toList());
    }

    @Override
    public void createAlerte(Long userId, AlerteDTO alerteDto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        Alerte entity = new Alerte();
        entity.setCategorie(alerteDto.getCategorie());
        entity.setType(alerteDto.getType());
        entity.setVille(alerteDto.getVille());
        entity.setPrixMax(alerteDto.getPrix());
        entity.setDateCreation(LocalDate.now()); // Date du jour
        entity.setUser(user);

        // On transforme la List de mots-clés ["villa", "casablanca"] en String "villa,casablanca"
        if (alerteDto.getMotsCles() != null) {
            entity.setMotsCles(String.join(",", alerteDto.getMotsCles()));
        }

        alerteRepository.save(entity);
    }


    @Override
    public void deleteAlerte(Long alerteId) {
        if (!alerteRepository.existsById(alerteId)) {
            throw new RuntimeException("Alerte introuvable");
        }
        alerteRepository.deleteById(alerteId);
    }
}
