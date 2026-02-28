package com.university.gestionetudiants.controller;

import com.university.gestionetudiants.model.Filiere;
import com.university.gestionetudiants.service.FiliereService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "filieres/list";
    }

    @GetMapping("/ajouter")
    public String showAddForm(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    @PostMapping("/ajouter")
    public String addFiliere(@Valid @ModelAttribute("filiere") Filiere filiere, BindingResult result,
            RedirectAttributes redirectAttributes) {
        if (result.hasErrors())
            return "filieres/form";
        try {
            filiereService.saveFiliere(filiere);
            redirectAttributes.addFlashAttribute("success", "Filière ajoutée avec succès");
            return "redirect:/filieres";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout : " + e.getMessage());
            return "redirect:/filieres/ajouter";
        }
    }

    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return filiereService.getFiliereById(id)
                .map(filiere -> {
                    model.addAttribute("filiere", filiere);
                    return "filieres/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Filière non trouvée");
                    return "redirect:/filieres";
                });
    }

    @PostMapping("/modifier/{id}")
    public String updateFiliere(@PathVariable Long id, @Valid @ModelAttribute("filiere") Filiere filiere,
            BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors())
            return "filieres/form";
        try {
            filiere.setId(id);
            filiereService.saveFiliere(filiere);
            redirectAttributes.addFlashAttribute("success", "Filière modifiée avec succès");
            return "redirect:/filieres";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification : " + e.getMessage());
            return "redirect:/filieres/modifier/" + id;
        }
    }

    @GetMapping("/supprimer/{id}")
    public String deleteFiliere(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            filiereService.deleteFiliere(id);
            redirectAttributes.addFlashAttribute("success", "Filière supprimée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/filieres";
    }
}
