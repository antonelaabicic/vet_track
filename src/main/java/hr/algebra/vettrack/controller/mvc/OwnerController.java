package hr.algebra.vettrack.controller.mvc;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.service.OwnerService;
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
@RequestMapping("/owners")
@AllArgsConstructor
public class OwnerController {

    private final OwnerService ownerService;
    private final DashboardModelHelper dashboardModelHelper;

    @PostMapping
    public String save(@Valid @ModelAttribute("newOwner") OwnerDto ownerDto,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            dashboardModelHelper.populateLists(model);

            model.addAttribute("newAnimal", new AnimalDto());
            model.addAttribute("newSpecies", new SpeciesDto());
            model.addAttribute("openModal", "addOwnerModal");

            return "dashboard";
        }

        ownerService.save(ownerDto);
        redirectAttributes.addFlashAttribute("successMessage",
                ownerDto.getFirstName() + " " + ownerDto.getLastName() + " added successfully.");
        return "redirect:/dashboard#owners";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("editOwner") OwnerDto ownerDto,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            dashboardModelHelper.populateLists(model);

            model.addAttribute("newOwner", new OwnerDto());
            model.addAttribute("newAnimal", new AnimalDto());
            model.addAttribute("newSpecies", new SpeciesDto());
            model.addAttribute("editOwnerId", id);
            model.addAttribute("openModal", "ownerEditModal__" + id);

            return "dashboard";
        }

        ownerService.update(id, ownerDto);
        redirectAttributes.addFlashAttribute("successMessage",
                ownerDto.getFirstName() + " " + ownerDto.getLastName() + " edited successfully.");
        return "redirect:/dashboard#owners";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<OwnerDto> ownerDto = ownerService.findById(id);
        if (ownerDto.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Owner not found.");
            return "redirect:/dashboard#owners";
        }

        ownerService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage",
                ownerDto.get().getFirstName() + " " + ownerDto.get().getLastName() + " deleted successfully.");
        return "redirect:/dashboard#owners";
    }
}