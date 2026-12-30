package hr.algebra.vettrack.controller.mvc;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.service.AnimalService;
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
@RequestMapping("/animals")
@AllArgsConstructor
public class AnimalController {

    private final AnimalService animalService;
    private final DashboardModelHelper dashboardModelHelper;

    @PostMapping
    public String save(@Valid @ModelAttribute("newAnimal") AnimalDto animalDto,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            dashboardModelHelper.populateLists(model);

            model.addAttribute("newOwner", new OwnerDto());
            model.addAttribute("newSpecies", new SpeciesDto());
            model.addAttribute("openModal", "addAnimalModal");

            return "dashboard";
        }

        animalService.save(animalDto);
        redirectAttributes.addFlashAttribute("successMessage",
                animalDto.getName() + " added successfully.");

        return "redirect:/dashboard#animals";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("editAnimal") AnimalDto animalDto,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            dashboardModelHelper.populateLists(model);

            model.addAttribute("newOwner", new OwnerDto());
            model.addAttribute("newAnimal", new AnimalDto());
            model.addAttribute("newSpecies", new SpeciesDto());
            model.addAttribute("editAnimalId", id);
            model.addAttribute("openModal", "animalEditModal__" + id);

            return "dashboard";
        }

        animalService.update(id, animalDto);
        redirectAttributes.addFlashAttribute("successMessage",
                animalDto.getName() + " edited successfully.");
        return "redirect:/dashboard#animals";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         RedirectAttributes redirectAttributes) {

        Optional<AnimalDto> animalDto = animalService.findById(id);

        if (animalDto.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Animal not found.");
            return "redirect:/dashboard#animals";
        }

        animalService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage",
                animalDto.get().getName() + " deleted successfully.");
        return "redirect:/dashboard#animals";
    }
}