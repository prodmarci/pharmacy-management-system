package io.github.prodmarci.pharmacy.repository;

import io.github.prodmarci.pharmacy.model.Order;
import io.github.prodmarci.pharmacy.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByOrderDateDesc(User user);
}
