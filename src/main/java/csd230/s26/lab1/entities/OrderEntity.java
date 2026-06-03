package csd230.s26.lab1.entities;

import csd230.s26.lab1.pojos.SaleableItem;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "orders")

public class OrderEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private double totalAmount;


  @ManyToMany
  @JoinTable(
          name="order_products",
          joinColumns = @JoinColumn(name="order_id"),
          inverseJoinColumns = @JoinColumn(name="product_id")
  )
  private Set<ProductEntity> products = new HashSet<>();


    public Long getId() {
        return orderId;
    }

    public void setId(Long id) {
        this.orderId = id;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Set<ProductEntity> getProducts() {
        return products;
    }

    public void setProducts(Set<ProductEntity> products) {
        this.products = products;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderEntity that = (OrderEntity) o;
        return Double.compare(totalAmount, that.totalAmount) == 0 && Objects.equals(orderId, that.orderId) && Objects.equals(products, that.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, totalAmount, products);
    }

    @Override
    public String toString() {
        return "OrderEntity{" +
                "id=" + orderId +
                ", totalAmount=" + totalAmount +
                ", products=" + products +
                '}';
    }
}