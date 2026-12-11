package io.github.prodmarci.pharmacy.model;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    @ManyToOne
    @JoinColumn(name = "medicine_id")
    private Medicine medicine;

    private Integer quantity;

    private Double priceAtPurchase;

    public OrderItem() {}
    public OrderItem(Order order, Medicine medicine, Integer quantity, Double priceAtPurchase) {
        this.order = order;
        this.medicine = medicine;
        this.quantity = quantity;
        this.priceAtPurchase = priceAtPurchase;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public Order getOrder() {return order;}
    public void setOrder(Order order) {this.order = order;}

    public Medicine getMedicine() {return medicine;}
    public void setMedicine(Medicine medicine) {this.medicine = medicine;}

    public Integer getQuantity() {return quantity;}
    public void setQuantity(Integer quantity) {this.quantity = quantity;}

    public Double getPriceAtPurchase() {return priceAtPurchase;}
    public void setPriceAtPurchase(Double priceAtPurchase) {this.priceAtPurchase = priceAtPurchase;}
}
