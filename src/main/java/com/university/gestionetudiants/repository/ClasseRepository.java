package com.university.gestionetudiants.repository;

import com.university.gestionetudiants.model.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ClasseRepository extends JpaRepository<Classe, Long> {
    Optional<Classe> findByCode(String code);

    List<Classe> findByFiliereId(Long filiereId);

    List<Classe> findByNiveau(String niveau);

    boolean existsByCode(String code);
}
