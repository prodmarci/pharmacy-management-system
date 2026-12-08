package io.github.prodmarci.pharmacy.controller;

import io.github.prodmarci.pharmacy.model.Medicine;
import io.github.prodmarci.pharmacy.repository.MedicineRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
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

    @GetMapping("/medicines")
    public String listMedicines(Model model) {
        model.addAttribute("medicines", medicineRepository.findAll());
        return "medicines";
    }
}
