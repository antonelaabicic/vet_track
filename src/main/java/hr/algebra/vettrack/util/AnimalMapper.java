package hr.algebra.vettrack.util;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.model.Animal;
import hr.algebra.vettrack.model.Owner;
import hr.algebra.vettrack.model.Species;

public class AnimalMapper {

    private AnimalMapper() {
        throw new UnsupportedOperationException("AnimalMapper is a utility class.");
    }

    public static AnimalDto toDto(Animal animal) {
        return AnimalDto.builder()
                .id(animal.getId())
                .name(animal.getName())
                .dateOfBirth(animal.getDateOfBirth())
                .weight(animal.getWeight())
                .ownerId(animal.getOwner().getId())
                .ownerName(animal.getOwner().getFirstName() + " " + animal.getOwner().getLastName())
                .speciesId(animal.getSpecies().getId())
                .speciesName(animal.getSpecies().getName())
                .build();
    }

    public static Animal toEntity(AnimalDto dto, Owner owner, Species species) {
        return Animal.builder()
                .id(dto.getId())
                .name(dto.getName())
                .dateOfBirth(dto.getDateOfBirth())
                .weight(dto.getWeight())
                .owner(owner)
                .species(species)
                .build();
    }
}
