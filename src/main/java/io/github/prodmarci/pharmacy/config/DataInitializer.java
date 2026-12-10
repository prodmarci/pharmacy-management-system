package io.github.prodmarci.pharmacy.config;

import io.github.prodmarci.pharmacy.model.Medicine;
import io.github.prodmarci.pharmacy.model.User;
import io.github.prodmarci.pharmacy.repository.MedicineRepository;
import io.github.prodmarci.pharmacy.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final MedicineRepository medicineRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(MedicineRepository medicineRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.medicineRepository = medicineRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (medicineRepository.count() == 0) {
            medicineRepository.save(new Medicine("Paracetamol 500mg", "Pain Relief", 4.99, 150));
            medicineRepository.save(new Medicine("Amoxicillin 250mg", "Antibiotic", 12.50, 45));
            medicineRepository.save(new Medicine("Ibuprofen 400mg", "Anti-inflammatory", 6.25, 80));
        }

        if (userRepository.findByUsername("root").isEmpty()) {
            userRepository.save(new User("root", passwordEncoder.encode("root"), "ROLE_ADMIN"));
        }
    }
}