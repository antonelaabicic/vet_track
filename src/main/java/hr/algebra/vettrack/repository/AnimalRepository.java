package hr.algebra.vettrack.repository;

import hr.algebra.vettrack.model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {
    List<Animal> findByOwnerId(Long ownerId);
    List<Animal> findBySpeciesId(Long speciesId);
}
