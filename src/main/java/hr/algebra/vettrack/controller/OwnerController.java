package hr.algebra.vettrack.controller;

import hr.algebra.vettrack.dto.OwnerDto;
import hr.algebra.vettrack.service.OwnerService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/owners")
@AllArgsConstructor
public class OwnerController {

    private final OwnerService ownerService;

    @PostMapping
    public String save(@ModelAttribute("newOwner") OwnerDto ownerDto) {
        ownerService.save(ownerDto);
        return "redirect:/dashboard";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute OwnerDto ownerDto) {
        ownerService.update(id, ownerDto);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        ownerService.deleteById(id);
        return "redirect:/dashboard";
    }
}