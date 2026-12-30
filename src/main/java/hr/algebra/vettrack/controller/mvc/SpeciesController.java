package hr.algebra.vettrack.controller.mvc;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.service.SpeciesService;
import hr.algebra.vettrack.util.DashboardModelHelper;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/species")
@AllArgsConstructor
public class SpeciesController {

    private final SpeciesService speciesService;
    private final DashboardModelHelper dashboardModelHelper;

    @PostMapping
    public String save(@Valid @ModelAttribute("newSpecies") SpeciesDto speciesDto,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            dashboardModelHelper.populateLists(model);

            model.addAttribute("newOwner", new OwnerDto());
            model.addAttribute("newAnimal", new AnimalDto());
            model.addAttribute("openModal", "addSpeciesModal");

            return "dashboard";
        }
        speciesService.save(speciesDto);
        redirectAttributes.addFlashAttribute("successMessage",
                speciesDto.getName() + " added successfully.");
        return "redirect:/dashboard#species";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("editSpecies") SpeciesDto speciesDto,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            dashboardModelHelper.populateLists(model);

            model.addAttribute("newOwner", new OwnerDto());
            model.addAttribute("newAnimal", new AnimalDto());
            model.addAttribute("newSpecies", new SpeciesDto());
            model.addAttribute("editSpeciesId", id);
            model.addAttribute("openModal", "speciesEditModal__" + id);

            return "dashboard";
        }
        speciesService.update(id, speciesDto);
        redirectAttributes.addFlashAttribute("successMessage",
                speciesDto.getName() + " edited successfully.");
        return "redirect:/dashboard#species";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<SpeciesDto> speciesDto = speciesService.findById(id);
        if (speciesDto.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Species not found.");
            return "redirect:/dashboard#species";
        }

        speciesService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage",
                speciesDto.get().getName() + " deleted successfully.");
        return "redirect:/dashboard#species";
    }
}