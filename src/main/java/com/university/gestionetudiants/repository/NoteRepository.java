package com.university.gestionetudiants.repository;

import com.university.gestionetudiants.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByEtudiantId(Long etudiantId);

    List<Note> findByMatiereId(Long matiereId);

    @Query("SELECT n FROM Note n WHERE n.etudiant.id = :etudiantId AND n.matiere.id = :matiereId")
    List<Note> findByEtudiantAndMatiere(@Param("etudiantId") Long etudiantId, @Param("matiereId") Long matiereId);

    @Query("SELECT AVG(n.valeur) FROM Note n WHERE n.etudiant.id = :etudiantId")
    Double getMoyenneEtudiant(@Param("etudiantId") Long etudiantId);
}
