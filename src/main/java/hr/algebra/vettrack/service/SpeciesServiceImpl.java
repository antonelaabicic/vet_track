package hr.algebra.vettrack.service;

import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.model.Animal;
import hr.algebra.vettrack.model.Species;
import hr.algebra.vettrack.repository.AnimalRepository;
import hr.algebra.vettrack.repository.SpeciesRepository;
import hr.algebra.vettrack.util.SpeciesMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class SpeciesServiceImpl implements SpeciesService {

    private final SpeciesRepository speciesRepository;
    private final AnimalRepository animalRepository;

    @Override
    public List<SpeciesDto> findAll() {
        return speciesRepository.findAll()
                .stream()
                .map(SpeciesMapper::toDto)
                .toList();
    }

    @Override
    public Optional<SpeciesDto> findById(Long id) {
        return speciesRepository.findById(id)
                .map(SpeciesMapper::toDto);
    }

    @Override
    public void save(SpeciesDto dto) {
        Species species = SpeciesMapper.toEntity(dto);
        speciesRepository.save(species);
    }

    @Override
    public void update(Long id, SpeciesDto dto) {
        Species existingSpecies = speciesRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Species not found."));

        existingSpecies.setName(dto.getName());

        speciesRepository.save(existingSpecies);
    }

    @Override
    public void deleteById(Long id) {
        Species species = speciesRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Species not found."));

        List<Animal> animals = animalRepository.findBySpeciesId(id);

        animalRepository.deleteAll(animals);
        speciesRepository.delete(species);
    }
}
