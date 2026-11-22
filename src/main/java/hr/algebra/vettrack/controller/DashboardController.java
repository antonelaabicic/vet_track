package hr.algebra.vettrack.controller;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.service.AnimalService;
import hr.algebra.vettrack.service.OwnerService;
import hr.algebra.vettrack.service.SpeciesService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@AllArgsConstructor
public class DashboardController {

    private final OwnerService ownerService;
    private final AnimalService animalService;
    private final SpeciesService speciesService;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("owners", ownerService.findAll());
        model.addAttribute("animals", animalService.findAll());
        model.addAttribute("speciesList", speciesService.findAll());

        model.addAttribute("newOwner", new OwnerDto());
        model.addAttribute("newAnimal", new AnimalDto());
        model.addAttribute("newSpecies", new SpeciesDto());

        return "dashboard";
    }
}