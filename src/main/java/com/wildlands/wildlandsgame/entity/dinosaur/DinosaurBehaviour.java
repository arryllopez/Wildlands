package com.wildlands.wildlandsgame.entity.dinosaur;

public class DinosaurBehaviour {

    // Personality characteristics
    private double aggression;
    private double intelligence;
    private double sociability;
    private double curiosity;
    private double fear;
    private double territoriality;

    // Behaviour characteristics
    private boolean isTerritorial;
    private boolean isPackAnimal;
    private boolean isNocturnal;
    private boolean isDomesticated;

    // Constructor
    public DinosaurBehaviour(double aggression, double intelligence, double sociability, double curiosity,
                             double fear, double territoriality, boolean isTerritorial, boolean isPackAnimal,
                             boolean isNocturnal, boolean isDomesticated) {
        this.aggression = aggression;
        this.intelligence = intelligence;
        this.sociability = sociability;
        this.curiosity = curiosity;
        this.fear = fear;
        this.territoriality = territoriality;
        this.isTerritorial = isTerritorial;
        this.isPackAnimal = isPackAnimal;
        this.isNocturnal = isNocturnal; 
        this.isDomesticated = isDomesticated;
    }

    // Behaviour checks
    public void checkBehaviour() {
        this.fear = 50;
        this.territoriality = 50;

        this.isTerritorial = false;
        this.isPackAnimal = false;
        this.isNocturnal = false;
        this.isDomesticated = false;
    }

    // Behaviour checks
    public boolean isAggressive() {
        return aggression > 70;
    }

    public boolean isSocial() {
        return sociability > 60;
    }

    public boolean isFearful() {
        return fear > 70;
    }

    public boolean isCurious() {
        return curiosity > 60;
    }

    // Getters and setters
    public double getAggression() {
        return aggression;
    }

    public void setAggression(double aggression) {
        this.aggression = aggression;
    }

    public double getIntelligence() {
        return intelligence;
    }

    public void setIntelligence(double intelligence) {
        this.intelligence = intelligence;
    }

    public double getSociability() {
        return sociability;
    }

    public void setSociability(double sociability) {
        this.sociability = sociability;
    }

    public double getCuriosity() {
        return curiosity;
    }

    public void setCuriosity(double curiosity) {
        this.curiosity = curiosity;
    }

    public double getFear() {
        return fear;
    }

    public void setFear(double fear) {
        this.fear = fear;
    }

    public double getTerritoriality() {
        return territoriality;
    }

    public void setTerritoriality(double territoriality) {
        this.territoriality = territoriality;
    }

    public boolean isTerritorial() {
        return isTerritorial;
    }

    public void setTerritorial(boolean territorial) {
        this.isTerritorial = territorial;
    }

    public boolean isPackAnimal() {
        return isPackAnimal;
    }

    public void setPackAnimal(boolean packAnimal) {
        this.isPackAnimal = packAnimal;
    }

    public boolean isNocturnal() {
        return isNocturnal;
    }

    public void setNocturnal(boolean nocturnal) {
        this.isNocturnal = nocturnal;
    }

    public boolean isDomesticated() {
        return isDomesticated;
    }

    public void setDomesticated(boolean domesticated) {
        this.isDomesticated = domesticated;
    }

}