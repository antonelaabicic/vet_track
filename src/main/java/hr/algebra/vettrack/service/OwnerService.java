package hr.algebra.vettrack.service;

import hr.algebra.vettrack.dto.OwnerDto;

import java.util.List;
import java.util.Optional;

public interface OwnerService {
    List<OwnerDto> findAll();
    Optional<OwnerDto> findById(Long id);
    void save(OwnerDto dto);
    void update(Long id, OwnerDto dto);
    void deleteById(Long id);
}
