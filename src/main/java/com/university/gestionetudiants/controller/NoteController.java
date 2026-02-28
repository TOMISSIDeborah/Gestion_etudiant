package com.university.gestionetudiants.controller;

import com.university.gestionetudiants.model.Note;
import com.university.gestionetudiants.service.EtudiantService;
import com.university.gestionetudiants.service.MatiereService;
import com.university.gestionetudiants.service.NoteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private MatiereService matiereService;

    @GetMapping
    public String listNotes(Model model) {
        model.addAttribute("notes", noteService.getAllNotes());
        return "notes/list";
    }

    @GetMapping("/etudiant/{etudiantId}")
    public String listNotesByEtudiant(@PathVariable Long etudiantId, Model model,
            RedirectAttributes redirectAttributes) {
        return etudiantService.getEtudiantById(etudiantId)
                .map(etudiant -> {
                    model.addAttribute("etudiant", etudiant);
                    model.addAttribute("notes", noteService.getNotesByEtudiant(etudiantId));
                    model.addAttribute("moyenne", noteService.getMoyenneEtudiant(etudiantId));
                    return "notes/etudiant";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Étudiant non trouvé");
                    return "redirect:/notes";
                });
    }

    @GetMapping("/ajouter")
    public String showAddForm(Model model) {
        model.addAttribute("note", new Note());
        model.addAttribute("etudiants", etudiantService.getAllEtudiants());
        model.addAttribute("matieres", matiereService.getAllMatieres());
        return "notes/form";
    }

    @PostMapping("/ajouter")
    public String addNote(@Valid @ModelAttribute("note") Note note, BindingResult result,
            RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("etudiants", etudiantService.getAllEtudiants());
            model.addAttribute("matieres", matiereService.getAllMatieres());
            return "notes/form";
        }
        try {
            noteService.saveNote(note);
            redirectAttributes.addFlashAttribute("success", "Note ajoutée avec succès");
            return "redirect:/notes";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout : " + e.getMessage());
            return "redirect:/notes/ajouter";
        }
    }

    @GetMapping("/supprimer/{id}")
    public String deleteNote(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            noteService.deleteNote(id);
            redirectAttributes.addFlashAttribute("success", "Note supprimée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/notes";
    }
}
