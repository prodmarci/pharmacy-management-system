package io.github.prodmarci.pharmacy.controller;

import io.github.prodmarci.pharmacy.model.Medicine;
import io.github.prodmarci.pharmacy.repository.MedicineRepository;
import jakarta.validation.Valid;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/medicines")
public class MedicineController {

    private final MedicineRepository medicineRepository;

    public MedicineController(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    // Pre-populate with dummy items on startup
    @Bean
    public CommandLineRunner initDatabase() {
        return args -> {
            if (medicineRepository.count() == 0) {
                medicineRepository.save(new Medicine("Paracetamol 500mg", "Pain Relief", 4.99, 150));
                medicineRepository.save(new Medicine("Amoxicillin 250mg", "Antibiotic", 12.50, 45));
                medicineRepository.save(new Medicine("Ibuprofen 400mg", "Anti-inflammatory", 6.25, 80));
            }
        };
    }

    // READ (List all medicines)
    @GetMapping
    public String listMedicines(Model model) {
        model.addAttribute("medicines", medicineRepository.findAll());
        return "medicines";
    }

    // CREATE (Empty form for adding medicines)
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("medicine", new Medicine());
        return "medicine-form";
    }

    // CREATE AND UPDATE (Save new or edited medicine)
    @PostMapping("/save")
    public String saveMedicine(@Valid @ModelAttribute("medicine") Medicine medicine, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "medicine-form";
        }
        medicineRepository.save(medicine);
        return "redirect:/medicines";
    }

    // UPDATE (Load existing medicine into the form)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid medicine ID:" + id));
        model.addAttribute("medicine", medicine);
        return "medicine-form";
    }

    // DELETE (Remove medicine by ID)
    @GetMapping("/delete/{id}")
    public String deleteMedicine(@PathVariable("id") Long id, Model model) {
        medicineRepository.deleteById(id);
        return "redirect:/medicines";
    }
}
