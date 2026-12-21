package com.wildlands.wildlandsgame.entity.dinosaur;

public final class VelociraptorSpecies {
    public static final DinosaurSpecies DEFINITION = DinosaurSpecies.builder()
            .species("Velociraptor mongoliensis")
            .diet(DinosaurDiet.CARNIVORE)
            .habitat("Late Cretaceous Mongolia")
            .baseStats(new DinosaurStats(
                    20.0, 20.0, 15.0, 0.5, 2.0, 0.3, 35.0, 70.0))
            .baseBehaviour(new DinosaurBehaviour(
                    70.0, 60.0, 40.0, 60.0, 45.0, 35.0,
                    false, false, false, false))
            .build();

    private VelociraptorSpecies() {
    }
}
