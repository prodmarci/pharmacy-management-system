package io.github.prodmarci.pharmacy.service;

import io.github.prodmarci.pharmacy.model.CartItem;
import io.github.prodmarci.pharmacy.model.Medicine;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@SessionScope
public class CartService {
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public void addMedicine(Medicine medicine, int quantity) {
        if (medicine == null || quantity <= 0 || medicine.getQuantity() <= 0) {
            return;
        }

        CartItem existing = items.get(medicine.getId());
        int desiredQuantity = (existing != null) ? existing.getQuantity() + quantity : quantity;
        int finalQuantity = Math.min(desiredQuantity, medicine.getQuantity());

        if (existing != null) {
            existing.setMedicine(medicine);
            existing.setQuantity(finalQuantity);
        } else {
            items.put(medicine.getId(), new CartItem(medicine, finalQuantity));
        }
    }

    public void removeMedicine(Long medicineId) {
        items.remove(medicineId);
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items.values()) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}
