package com.wildlands.wildlandsgame.entity.dinosaur;

public class DinosaurStats {
    
    private double health;
    private double maxHealth;
    private double weight;
    private double height;
    private double length;
    private double speed;
    private double strength;
    private double stamina;


    // Constructor for the DinosaurStats class that initializes all dinosaur attributes.
    public DinosaurStats(double health, double maxHealth, double weight, double height,
                         double length, double speed, double strength, double stamina) {
        this.health = health;
        this.maxHealth = maxHealth;
        this.weight = weight;
        this.height = height;
        this.length = length;
        this.speed = speed;
        this.strength = strength;
        this.stamina = stamina;
    }

    // Getter and setter methods for the health attribute
    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {
        this.health = health;
    }

    // Getter and setter methods for the maxHealth attribute
    public double getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(double maxHealth) {
        this.maxHealth = maxHealth;
    }

    // Getter and setter methods for the weight attribute
    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    // Getter and setter methods for the height attribute
    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    // Getter and setter methods for the length attribute
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    // Getter and setter methods for the speed attribute
    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    // Getter and setter methods for the strength attribute
    public double getStrength() {
        return strength;
    }

    public void setStrength(double strength) {
        this.strength = strength;
    }

    // Getter and setter methods for the stamina attribute
    public double getStamina() {
        return stamina;
    }

    public void setStamina(double stamina) {
        this.stamina = stamina;
    }
}