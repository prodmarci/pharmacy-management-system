package io.github.prodmarci.pharmacy.controller;

import io.github.prodmarci.pharmacy.model.*;
import io.github.prodmarci.pharmacy.repository.MedicineRepository;
import io.github.prodmarci.pharmacy.repository.OrderRepository;
import io.github.prodmarci.pharmacy.repository.UserRepository;
import io.github.prodmarci.pharmacy.service.CartService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    private final MedicineRepository medicineRepository;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public CartController(CartService cartService, MedicineRepository medicineRepository, UserRepository userRepository, OrderRepository orderRepository) {
        this.cartService = cartService;
        this.medicineRepository = medicineRepository;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @PostMapping("/add/{id}")
    public String addToCart(@PathVariable Long id, @RequestParam(defaultValue = "1") int quantity) {
        medicineRepository.findById(id)
                .ifPresent(medicine -> {cartService.addMedicine(medicine, quantity);});
        return "redirect:/medicines";
    }

    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("cartItems", cartService.getItems());
        model.addAttribute("totalAmount", cartService.getTotalAmount());
        return "cart";
    }

    @PostMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id) {
        cartService.removeMedicine(id);
        return "redirect:/cart";
    }

    @PostMapping("/checkout")
    @Transactional
    public String checkout(Principal principal, RedirectAttributes redirectAttributes) {
        if (cartService.isEmpty()) {
            return "redirect:/cart";
        }

        // Validate stock for cart items
        for (CartItem item : cartService.getItems()) {
            Medicine liveMedicine = medicineRepository.findById(item.getMedicine().getId())
                    .orElseThrow();
            if (liveMedicine.getQuantity() < item.getQuantity()) {
                redirectAttributes.addFlashAttribute("error",
                        "Not enough stock available for " + liveMedicine.getName());
                return "redirect:/cart";
            }
        }

        User user = userRepository.findByUsername(principal.getName()).orElseThrow();

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(cartService.getTotalAmount());

        for (CartItem item : cartService.getItems()) {
            Medicine liveMedicine = medicineRepository.findById(item.getMedicine().getId())
                    .orElseThrow();
            liveMedicine.setQuantity(liveMedicine.getQuantity() - item.getQuantity());
            medicineRepository.save(liveMedicine);

            OrderItem orderItem = new OrderItem(
                    order,
                    liveMedicine,
                    item.getQuantity(),
                    liveMedicine.getPrice()
            );
            order.getItems().add(orderItem);
        }

        orderRepository.save(order);
        cartService.clear();

        return "redirect:/orders";
    }
}
