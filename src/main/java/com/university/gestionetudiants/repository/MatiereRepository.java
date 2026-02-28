package com.university.gestionetudiants.repository;

import com.university.gestionetudiants.model.Matiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MatiereRepository extends JpaRepository<Matiere, Long> {
    Optional<Matiere> findByCode(String code);

    List<Matiere> findByClasseId(Long classeId);

    List<Matiere> findByNomContainingIgnoreCase(String nom);
}
