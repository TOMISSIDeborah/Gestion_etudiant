package com.university.gestionetudiants.service;

import com.university.gestionetudiants.model.Matiere;
import com.university.gestionetudiants.repository.MatiereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MatiereService {

    @Autowired
    private MatiereRepository matiereRepository;

    @Autowired
    private ClasseService classeService;

    public List<Matiere> getAllMatieres() {
        return matiereRepository.findAll();
    }

    public Optional<Matiere> getMatiereById(Long id) {
        return matiereRepository.findById(id);
    }

    public Matiere saveMatiere(Matiere matiere) {
        return matiereRepository.save(matiere);
    }

    public void deleteMatiere(Long id) {
        matiereRepository.deleteById(id);
    }

    public List<Matiere> getMatieresByClasse(Long classeId) {
        return matiereRepository.findByClasseId(classeId);
    }

    public Matiere assignerClasse(Long matiereId, Long classeId) {
        Matiere matiere = getMatiereById(matiereId).orElseThrow(() -> new RuntimeException("Matière non trouvée"));
        matiere.setClasse(
                classeService.getClasseById(classeId).orElseThrow(() -> new RuntimeException("Classe non trouvée")));
        return matiereRepository.save(matiere);
    }
}
