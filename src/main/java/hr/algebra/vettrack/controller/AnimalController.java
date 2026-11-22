package hr.algebra.vettrack.controller;

import hr.algebra.vettrack.dto.AnimalDto;
import hr.algebra.vettrack.service.AnimalService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/animals")
@AllArgsConstructor
public class AnimalController {

    private final AnimalService animalService;

    @PostMapping
    public String save(@ModelAttribute("newAnimal") AnimalDto animalDto) {
        animalService.save(animalDto);
        return "redirect:/dashboard";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute AnimalDto animalDto) {
        animalService.update(id, animalDto);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        animalService.deleteById(id);
        return "redirect:/dashboard";
    }
}