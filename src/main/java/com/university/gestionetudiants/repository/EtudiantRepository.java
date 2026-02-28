package com.university.gestionetudiants.repository;

import com.university.gestionetudiants.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByMatricule(String matricule);

    Optional<Etudiant> findByEmail(String email);

    List<Etudiant> findByNomContainingIgnoreCase(String nom);

    List<Etudiant> findByClasseId(Long classeId);

    @Query("SELECT e FROM Etudiant e WHERE e.classe.filiere.id = :filiereId")
    List<Etudiant> findByFiliereId(@Param("filiereId") Long filiereId);

    @Query("SELECT COUNT(e) FROM Etudiant e WHERE e.classe.id = :classeId")
    long countByClasseId(@Param("classeId") Long classeId);
}
