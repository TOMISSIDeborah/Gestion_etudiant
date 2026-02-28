package com.university.gestionetudiants.service;

import com.university.gestionetudiants.model.Classe;
import com.university.gestionetudiants.repository.ClasseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClasseService {

    @Autowired
    private ClasseRepository classeRepository;

    public List<Classe> getAllClasses() {
        return classeRepository.findAll();
    }

    public Optional<Classe> getClasseById(Long id) {
        return classeRepository.findById(id);
    }

    public Classe saveClasse(Classe classe) {
        if (classe.getId() == null && classeRepository.existsByCode(classe.getCode())) {
            throw new RuntimeException("Une classe avec ce code existe déjà");
        }
        return classeRepository.save(classe);
    }

    public void deleteClasse(Long id) {
        classeRepository.deleteById(id);
    }

    public List<Classe> getClassesByFiliere(Long filiereId) {
        return classeRepository.findByFiliereId(filiereId);
    }
}
