package com.university.gestionetudiants.controller;

import com.university.gestionetudiants.model.Matiere;
import com.university.gestionetudiants.service.ClasseService;
import com.university.gestionetudiants.service.MatiereService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/matieres")
public class MatiereController {

    @Autowired
    private MatiereService matiereService;

    @Autowired
    private ClasseService classeService;

    @GetMapping
    public String listMatieres(Model model) {
        model.addAttribute("matieres", matiereService.getAllMatieres());
        return "matieres/list";
    }

    @GetMapping("/ajouter")
    public String showAddForm(Model model) {
        model.addAttribute("matiere", new Matiere());
        model.addAttribute("classes", classeService.getAllClasses());
        return "matieres/form";
    }

    @PostMapping("/ajouter")
    public String addMatiere(@Valid @ModelAttribute("matiere") Matiere matiere, BindingResult result,
            RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("classes", classeService.getAllClasses());
            return "matieres/form";
        }
        try {
            matiereService.saveMatiere(matiere);
            redirectAttributes.addFlashAttribute("success", "Matière ajoutée avec succès");
            return "redirect:/matieres";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout : " + e.getMessage());
            return "redirect:/matieres/ajouter";
        }
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return matiereService.getMatiereById(id)
                .map(matiere -> {
                    model.addAttribute("matiere", matiere);
                    model.addAttribute("classes", classeService.getAllClasses());
                    return "matieres/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Matière non trouvée");
                    return "redirect:/matieres";
                });
    }

    @PostMapping("/modifier/{id}")
    public String updateMatiere(@PathVariable Long id, @Valid @ModelAttribute("matiere") Matiere matiere,
            BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("classes", classeService.getAllClasses());
            return "matieres/form";
        }
        try {
            matiere.setId(id);
            matiereService.saveMatiere(matiere);
            redirectAttributes.addFlashAttribute("success", "Matière modifiée avec succès");
            return "redirect:/matieres";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification : " + e.getMessage());
            return "redirect:/matieres/modifier/" + id;
        }
    }

    @GetMapping("/supprimer/{id}")
    public String deleteMatiere(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            matiereService.deleteMatiere(id);
            redirectAttributes.addFlashAttribute("success", "Matière supprimée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/matieres";
    }
}
