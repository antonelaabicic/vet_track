package hr.algebra.vettrack.util;

import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.model.Owner;

public class OwnerMapper {

    private OwnerMapper() {
        throw new UnsupportedOperationException("OwnerMapper is a utility class.");
    }

    public static OwnerDto toDto(Owner owner) {
        return OwnerDto.builder()
                .id(owner.getId())
                .firstName(owner.getFirstName())
                .lastName(owner.getLastName())
                .email(owner.getEmail())
                .build();
    }

    public static Owner toEntity(OwnerDto dto) {
        return Owner.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .build();
    }
}
