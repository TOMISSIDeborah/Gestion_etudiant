package com.university.gestionetudiants.controller;

import com.university.gestionetudiants.model.Etudiant;
import com.university.gestionetudiants.service.ClasseService;
import com.university.gestionetudiants.service.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private ClasseService classeService;

    @GetMapping
    public String listEtudiants(Model model) {
        model.addAttribute("etudiants", etudiantService.getAllEtudiants());
        return "etudiants/list";
    }

    @GetMapping("/ajouter")
    public String showAddForm(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("classes", classeService.getAllClasses());
        return "etudiants/form";
    }

    @PostMapping("/ajouter")
    public String addEtudiant(@Valid @ModelAttribute("etudiant") Etudiant etudiant, BindingResult result,
            RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("classes", classeService.getAllClasses());
            return "etudiants/form";
        }
        try {
            etudiantService.saveEtudiant(etudiant);
            redirectAttributes.addFlashAttribute("success", "Étudiant ajouté avec succès");
            return "redirect:/etudiants";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout : " + e.getMessage());
            return "redirect:/etudiants/ajouter";
        }
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return etudiantService.getEtudiantById(id)
                .map(etudiant -> {
                    model.addAttribute("etudiant", etudiant);
                    model.addAttribute("classes", classeService.getAllClasses());
                    return "etudiants/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Étudiant non trouvé");
                    return "redirect:/etudiants";
                });
    }

    @PostMapping("/modifier/{id}")
    public String updateEtudiant(@PathVariable Long id, @Valid @ModelAttribute("etudiant") Etudiant etudiant,
            BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("classes", classeService.getAllClasses());
            return "etudiants/form";
        }
        try {
            etudiant.setId(id);
            etudiantService.saveEtudiant(etudiant);
            redirectAttributes.addFlashAttribute("success", "Étudiant modifié avec succès");
            return "redirect:/etudiants";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification : " + e.getMessage());
            return "redirect:/etudiants/modifier/" + id;
        }
    }

    @GetMapping("/supprimer/{id}")
    public String deleteEtudiant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            etudiantService.deleteEtudiant(id);
            redirectAttributes.addFlashAttribute("success", "Étudiant supprimé avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/etudiants";
    }
}
