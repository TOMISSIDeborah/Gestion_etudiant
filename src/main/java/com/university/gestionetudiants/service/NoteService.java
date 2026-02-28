package com.university.gestionetudiants.service;

import com.university.gestionetudiants.model.Note;
import com.university.gestionetudiants.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private MatiereService matiereService;

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }

    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    public void deleteNote(Long id) {
        noteRepository.deleteById(id);
    }

    public List<Note> getNotesByEtudiant(Long etudiantId) {
        return noteRepository.findByEtudiantId(etudiantId);
    }

    public List<Note> getNotesByMatiere(Long matiereId) {
        return noteRepository.findByMatiereId(matiereId);
    }

    public Double getMoyenneEtudiant(Long etudiantId) {
        return noteRepository.getMoyenneEtudiant(etudiantId);
    }

    public Note ajouterNote(Long etudiantId, Long matiereId, Double valeur, String semestre, String dateEvaluation,
            String commentaire) {
        Note note = new Note();
        note.setEtudiant(etudiantService.getEtudiantById(etudiantId)
                .orElseThrow(() -> new RuntimeException("Étudiant non trouvé")));
        note.setMatiere(matiereService.getMatiereById(matiereId)
                .orElseThrow(() -> new RuntimeException("Matière non trouvée")));
        note.setValeur(valeur);
        note.setSemestre(semestre);
        note.setDateEvaluation(dateEvaluation);
        note.setCommentaire(commentaire);
        return noteRepository.save(note);
    }
}
