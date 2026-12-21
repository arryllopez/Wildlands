package com.wildlands.wildlandsgame.entity.dinosaur;

import java.util.Objects;

public class DinosaurSpeciesBuilder {
    private String species;
    private DinosaurDiet diet;
    private String habitat;
    private DinosaurStats baseStats;
    private DinosaurBehaviour baseBehaviour;

    DinosaurSpeciesBuilder() {
    }

    DinosaurSpeciesBuilder(DinosaurSpecies defaults) {
        this.species = defaults.getSpecies();
        this.diet = defaults.getDiet();
        this.habitat = defaults.getHabitat();
        this.baseStats = defaults.getBaseStats();
        this.baseBehaviour = defaults.getBaseBehaviour();
    }

    public DinosaurSpeciesBuilder species(String species) {
        this.species = species;
        return this;
    }

    public DinosaurSpeciesBuilder diet(DinosaurDiet diet) {
        this.diet = diet;
        return this;
    }

    public DinosaurSpeciesBuilder habitat(String habitat) {
        this.habitat = habitat;
        return this;
    }

    public DinosaurSpeciesBuilder baseStats(DinosaurStats baseStats) {
        this.baseStats = baseStats;
        return this;
    }

    public DinosaurSpeciesBuilder baseBehaviour(DinosaurBehaviour baseBehaviour) {
        this.baseBehaviour = baseBehaviour;
        return this;
    }

    public DinosaurSpecies build() {
        return new DinosaurSpecies(
                Objects.requireNonNull(species, "species"),
                Objects.requireNonNull(diet, "diet"),
                Objects.requireNonNull(habitat, "habitat"),
                Objects.requireNonNull(baseStats, "baseStats"),
                Objects.requireNonNull(baseBehaviour, "baseBehaviour"));
    }
}
