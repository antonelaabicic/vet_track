package hr.algebra.vettrack.util;

import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.model.Species;

public class SpeciesMapper {

    private SpeciesMapper() {
        throw new UnsupportedOperationException("SpeciesMapper is a utility class.");
    }

    public static SpeciesDto toDto(Species species) {
        return SpeciesDto.builder()
                .id(species.getId())
                .name(species.getName())
                .build();
    }

    public static Species toEntity(SpeciesDto dto) {
        return Species.builder()
                .id(dto.getId())
                .name(dto.getName())
                .build();
    }
}
