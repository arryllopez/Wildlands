package com.wildlands.wildlandsgame.entity.dinosaur;

public class DinosaurEntity {
    
    private DinosaurNeeds needs;
    private DinosaurStats stats;
    private DinosaurBehaviour behaviour;
    private String species;
    private String diet; 
    private String habitat;
    private String state; 
    private String gender; 
    private int age; 
    private String maturity; 
    private int lifespan;

    // This is a constructor for the DinosaurEntity class that initializes the species, diet, habitat, and state attributes.
    public DinosaurEntity(String species, String diet, String habitat, String state) {
        this.species = species;
        this.diet = diet;
        this.habitat = habitat;
        this.state = state;
    }

    // Getter and setter methods for the species attribute 
    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    // Getter and setter methods for the diet attribute
    public String getDiet() {
        return diet;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }

    // Getter and setter methods for the habitat attribute
    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    // Getter and setter methods for the state attribute
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    // Methods that a dinosaur can perform 
    public void eat() {
        System.out.println(species + " is eating.");
    } 

    public void sleep() {
        System.out.println(species + " is sleeping.");
    }

    public void roar() { 
        System.out.println(species + " is roaring.");
    }

    // In particular, related to state... State = isHungry --> Hunting 
    public void hunt() { 
        System.out.println(species + " is hunting.");
    }

}