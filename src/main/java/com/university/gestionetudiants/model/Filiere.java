package com.university.gestionetudiants.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "filiere")
public class Filiere {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Le code de la filière est obligatoire")
    @Column(name = "code", unique = true)
    private String code;
    
    @NotBlank(message = "Le nom de la filière est obligatoire")
    @Column(name = "nom")
    private String nom;
    
    @Column(name = "description", length = 500)
    private String description;
    
    @Column(name = "duree")
    private Integer duree;
    
    @OneToMany(mappedBy = "filiere")
    private List<Classe> classes = new ArrayList<>();
    
    public Filiere() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getDuree() { return duree; }
    public void setDuree(Integer duree) { this.duree = duree; }
    
    public List<Classe> getClasses() { return classes; }
    public void setClasses(List<Classe> classes) { this.classes = classes; }
}
