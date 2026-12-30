package hr.algebra.vettrack.controller.mvc;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.util.DashboardModelHelper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@AllArgsConstructor
public class DashboardController {

    private final DashboardModelHelper dashboardModelHelper;

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        dashboardModelHelper.populateLists(model);

        model.addAttribute("newOwner", new OwnerDto());
        model.addAttribute("newAnimal", new AnimalDto());
        model.addAttribute("newSpecies", new SpeciesDto());

        return "dashboard";
    }
}