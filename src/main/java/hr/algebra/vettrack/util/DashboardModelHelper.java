package hr.algebra.vettrack.util;

import hr.algebra.vettrack.service.AnimalService;
import hr.algebra.vettrack.service.OwnerService;
import hr.algebra.vettrack.service.SpeciesService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;

@Component
@AllArgsConstructor
public class DashboardModelHelper {
    private final AnimalService animalService;
    private final OwnerService ownerService;
    private final SpeciesService speciesService;

    public void populateLists (Model model){
        model.addAttribute("owners", ownerService.findAll());
        model.addAttribute("animals", animalService.findAll());
        model.addAttribute("speciesList", speciesService.findAll());
    }
}
