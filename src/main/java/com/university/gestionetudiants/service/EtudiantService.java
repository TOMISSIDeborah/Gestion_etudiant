package com.university.gestionetudiants.service;

import com.university.gestionetudiants.model.Etudiant;
import com.university.gestionetudiants.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    public Optional<Etudiant> getEtudiantById(Long id) {
        return etudiantRepository.findById(id);
    }

    public Etudiant saveEtudiant(Etudiant etudiant) {
        if (etudiant.getId() == null) {
            Optional<Etudiant> existing = etudiantRepository.findByMatricule(etudiant.getMatricule());
            if (existing.isPresent()) {
                throw new RuntimeException("Un étudiant avec ce matricule existe déjà");
            }
        }
        return etudiantRepository.save(etudiant);
    }

    public void deleteEtudiant(Long id) {
        etudiantRepository.deleteById(id);
    }

    public List<Etudiant> searchEtudiants(String keyword) {
        return etudiantRepository.findByNomContainingIgnoreCase(keyword);
    }

    public List<Etudiant> getEtudiantsByClasse(Long classeId) {
        return etudiantRepository.findByClasseId(classeId);
    }

    public long countEtudiantsByClasse(Long classeId) {
        return etudiantRepository.countByClasseId(classeId);
    }
}
