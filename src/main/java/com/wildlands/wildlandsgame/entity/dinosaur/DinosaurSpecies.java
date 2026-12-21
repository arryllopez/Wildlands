package com.wildlands.wildlandsgame.entity.dinosaur;

import java.util.Objects;

public class DinosaurSpecies {
    private final String species;
    private final DinosaurDiet diet;
    private final String habitat;
    private final DinosaurStats baseStats;
    private final DinosaurBehaviour baseBehaviour;

    DinosaurSpecies(String species, DinosaurDiet diet, String habitat,
                    DinosaurStats baseStats, DinosaurBehaviour baseBehaviour) {
        this.species = Objects.requireNonNull(species, "species");
        this.diet = Objects.requireNonNull(diet, "diet");
        this.habitat = Objects.requireNonNull(habitat, "habitat");
        this.baseStats = copyStats(Objects.requireNonNull(baseStats, "baseStats"));
        this.baseBehaviour = copyBehaviour(Objects.requireNonNull(baseBehaviour, "baseBehaviour"));
    }

    public static DinosaurSpeciesBuilder builder() {
        return new DinosaurSpeciesBuilder();
    }

    public static DinosaurSpeciesBuilder builder(DinosaurSpecies defaults) {
        return new DinosaurSpeciesBuilder(Objects.requireNonNull(defaults, "defaults"));
    }

    public String getSpecies() {
        return species;
    }

    public DinosaurDiet getDiet() {
        return diet;
    }

    public String getHabitat() {
        return habitat;
    }

    public DinosaurStats getBaseStats() {
        return copyStats(baseStats);
    }

    public DinosaurBehaviour getBaseBehaviour() {
        return copyBehaviour(baseBehaviour);
    }

    private static DinosaurStats copyStats(DinosaurStats stats) {
        return new DinosaurStats(
                stats.getHealth(),
                stats.getMaxHealth(),
                stats.getWeight(),
                stats.getHeight(),
                stats.getLength(),
                stats.getSpeed(),
                stats.getStrength(),
                stats.getStamina());
    }

    private static DinosaurBehaviour copyBehaviour(DinosaurBehaviour behaviour) {
        return new DinosaurBehaviour(
                behaviour.getAggression(),
                behaviour.getIntelligence(),
                behaviour.getSociability(),
                behaviour.getCuriosity(),
                behaviour.getFear(),
                behaviour.getTerritoriality(),
                behaviour.isTerritorial(),
                behaviour.isPackAnimal(),
                behaviour.isNocturnal(),
                behaviour.isDomesticated());
    }
}
