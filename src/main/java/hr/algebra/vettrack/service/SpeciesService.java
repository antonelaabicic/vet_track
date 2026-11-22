package hr.algebra.vettrack.service;

import hr.algebra.vettrack.dto.SpeciesDto;

import java.util.List;
import java.util.Optional;

public interface SpeciesService {
    List<SpeciesDto> findAll();
    Optional<SpeciesDto> findById(Long id);
    void save(SpeciesDto dto);
    void update(Long id, SpeciesDto dto);
    void deleteById(Long id);
}
