package hr.algebra.vettrack.service;

import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.model.Animal;
import hr.algebra.vettrack.model.Owner;
import hr.algebra.vettrack.repository.AnimalRepository;
import hr.algebra.vettrack.repository.OwnerRepository;
import hr.algebra.vettrack.util.OwnerMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;
    private final AnimalRepository animalRepository;

    @Override
    public List<OwnerDto> findAll() {
        return ownerRepository.findAll()
                .stream()
                .map(OwnerMapper::toDto)
                .toList();
    }

    @Override
    public Optional<OwnerDto> findById(Long id) {
        return ownerRepository.findById(id)
                .map(OwnerMapper::toDto);
    }

    @Override
    public void save(OwnerDto dto) {
        Owner owner = OwnerMapper.toEntity(dto);
        ownerRepository.save(owner);
    }

    @Override
    public void update(Long id, OwnerDto dto) {
        Owner existingOwner = ownerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Owner not found."));

        existingOwner.setFirstName(dto.getFirstName());
        existingOwner.setLastName(dto.getLastName());
        existingOwner.setEmail(dto.getEmail());

        ownerRepository.save(existingOwner);
    }

    @Override
    public void deleteById(Long id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Owner not found."));

        List<Animal> animals = animalRepository.findByOwnerId(id);

        animalRepository.deleteAll(animals);
        ownerRepository.delete(owner);
    }
}
