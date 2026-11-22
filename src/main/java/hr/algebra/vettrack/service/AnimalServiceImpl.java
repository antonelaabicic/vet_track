package hr.algebra.vettrack.service;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.model.Animal;
import hr.algebra.vettrack.model.Owner;
import hr.algebra.vettrack.model.Species;
import hr.algebra.vettrack.repository.AnimalRepository;
import hr.algebra.vettrack.repository.OwnerRepository;
import hr.algebra.vettrack.repository.SpeciesRepository;
import hr.algebra.vettrack.util.AnimalMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AnimalServiceImpl implements AnimalService {

    private final AnimalRepository animalRepository;
    private final OwnerRepository ownerRepository;
    private final SpeciesRepository speciesRepository;

    @Override
    public List<AnimalDto> findAll() {
        return animalRepository.findAll()
                .stream()
                .map(AnimalMapper::toDto)
                .toList();
    }

    @Override
    public Optional<AnimalDto> findById(Long id) {
        return animalRepository.findById(id)
                .map(AnimalMapper::toDto);
    }

    @Override
    public void save(AnimalDto dto) {
        Owner owner = ownerRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new IllegalArgumentException("Owner not found."));

        Species species = speciesRepository.findById(dto.getSpeciesId())
                .orElseThrow(() -> new IllegalArgumentException("Species not found."));

        Animal animal = AnimalMapper.toEntity(dto, owner, species);
        animalRepository.save(animal);
    }

    @Override
    public void update(Long id, AnimalDto dto) {
        Animal existingAnimal = animalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found."));
        Owner owner = ownerRepository.findById(dto.getOwnerId())
                .orElseThrow(() -> new IllegalArgumentException("Owner not found."));
        Species species = speciesRepository.findById(dto.getSpeciesId())
                .orElseThrow(() -> new IllegalArgumentException("Species not found."));

        existingAnimal.setName(dto.getName());
        existingAnimal.setDateOfBirth(dto.getDateOfBirth());
        existingAnimal.setWeight(dto.getWeight());
        existingAnimal.setOwner(owner);
        existingAnimal.setSpecies(species);

        animalRepository.save(existingAnimal);
    }

    @Override
    public void deleteById(Long id) {
        Animal animal = animalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found."));

        animalRepository.delete(animal);
    }
}
