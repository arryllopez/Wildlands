package com.wildlands.wildlandsgame.entity.dinosaur;

public class DinosaurNeeds { 
    private double hunger;
    private double thirst; 
    private double energy; 
    private double stress;

    public DinosaurNeeds(double hunger, double thirst, double energy, double stress) { 
        this.hunger = hunger;
        this.thirst = thirst;
        this.energy = energy;
        this.stress = stress;
    }

    public double getHunger() {
        return hunger;
    }

    public void setHunger(double hunger) {
        this.hunger = hunger;
    }

    public double getThirst() {
        return thirst;
    }

    public void setThirst(double thirst) {
        this.thirst = thirst;
    }

    public double getEnergy() {
        return energy;
    }

    public void setEnergy(double energy) {
        this.energy = energy;
    }

    public double getStress() {
        return stress;
    }

    public void setStress(double stress) {
        this.stress = stress;
    }
}