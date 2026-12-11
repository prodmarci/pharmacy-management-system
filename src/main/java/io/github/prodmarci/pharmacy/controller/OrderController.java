package io.github.prodmarci.pharmacy.controller;

import io.github.prodmarci.pharmacy.model.User;
import io.github.prodmarci.pharmacy.repository.OrderRepository;
import io.github.prodmarci.pharmacy.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/orders")
public class OrderController {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderController(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String viewOrders(Principal principal, Model model) {
        User user = userRepository.findByUsername(principal.getName()).orElseThrow();
        model.addAttribute("orders", orderRepository.findByUserOrderByOrderDateDesc(user));
        return "orders";
    }
}
