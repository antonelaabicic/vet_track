package hr.algebra.vettrack.service;

import hr.algebra.vettrack.dto.AnimalDto;

import java.util.List;
import java.util.Optional;

public interface AnimalService {
    List<AnimalDto> findAll();
    Optional<AnimalDto> findById(Long id);
    void save(AnimalDto dto);
    void update(Long id, AnimalDto dto);
    void deleteById(Long id);
}
