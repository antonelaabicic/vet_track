package hr.algebra.vettrack.controller;

import hr.algebra.vettrack.dto.SpeciesDto;
import hr.algebra.vettrack.service.SpeciesService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/species")
@AllArgsConstructor
public class SpeciesController {

    private final SpeciesService speciesService;

    @PostMapping
    public String save(@ModelAttribute("newSpecies") SpeciesDto speciesDto) {
        speciesService.save(speciesDto);
        return "redirect:/dashboard";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute SpeciesDto speciesDto) {
        speciesService.update(id, speciesDto);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        speciesService.deleteById(id);
        return "redirect:/dashboard";
    }
}