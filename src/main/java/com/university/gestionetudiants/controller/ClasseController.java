package com.university.gestionetudiants.controller;

import com.university.gestionetudiants.model.Classe;
import com.university.gestionetudiants.service.ClasseService;
import com.university.gestionetudiants.service.FiliereService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/classes")
public class ClasseController {
    
    @Autowired
    private ClasseService classeService;
    
    @Autowired
    private FiliereService filiereService;
    
    @GetMapping
    public String listClasses(Model model) {
        model.addAttribute("classes", classeService.getAllClasses());
        return "classes/list";
    }
    
    @GetMapping("/ajouter")
    public String showAddForm(Model model) {
        model.addAttribute("classe", new Classe());
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "classes/form";
    }
    
    @PostMapping("/ajouter")
    public String addClasse(@Valid @ModelAttribute("classe") Classe classe, BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("filieres", filiereService.getAllFilieres());
            return "classes/form";
        }
        try {
            classeService.saveClasse(classe);
            redirectAttributes.addFlashAttribute("success", "Classe ajoutée avec succès");
            return "redirect:/classes";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de l'ajout : " + e.getMessage());
            return "redirect:/classes/ajouter";
        }
    }
    
    @GetMapping("/modifier/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        return classeService.getClasseById(id)
            .map(classe -> {
                model.addAttribute("classe", classe);
                model.addAttribute("filieres", filiereService.getAllFilieres());
                return "classes/form";
            })
            .orElseGet(() -> {
                redirectAttributes.addFlashAttribute("error", "Classe non trouvée");
                return "redirect:/classes";
            });
    }
    
    @PostMapping("/modifier/{id}")
    public String updateClasse(@PathVariable Long id, @Valid @ModelAttribute("classe") Classe classe, BindingResult result, RedirectAttributes redirectAttributes, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("filieres", filiereService.getAllFilieres());
            return "classes/form";
        }
        try {
            classe.setId(id);
            classeService.saveClasse(classe);
            redirectAttributes.addFlashAttribute("success", "Classe modifiée avec succès");
            return "redirect:/classes";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la modification : " + e.getMessage());
            return "redirect:/classes/modifier/" + id;
        }
    }
    
    @GetMapping("/supprimer/{id}")
    public String deleteClasse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            classeService.deleteClasse(id);
            redirectAttributes.addFlashAttribute("success", "Classe supprimée avec succès");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erreur lors de la suppression : " + e.getMessage());
        }
        return "redirect:/classes";
    }
}
