package io.github.prodmarci.pharmacy.repository;

import io.github.prodmarci.pharmacy.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {}
