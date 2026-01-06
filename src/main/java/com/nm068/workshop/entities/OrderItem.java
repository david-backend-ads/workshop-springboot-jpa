package com.nm068.workshop.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nm068.workshop.entities.pk.OrderItemPK;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "tb_order_item")
public class OrderItem implements Serializable {

    /**
     * EmbeddedId = o ID desta entidade é um objeto composto (OrderItemPK).
     */
    @EqualsAndHashCode.Include
    @EmbeddedId
    private OrderItemPK id = new OrderItemPK();

    private Integer quantity;
    private Double price;

    /**
     * Construtor prático para criar OrderItem sem montar o PK manualmente.
     */
    public OrderItem(Order order, Product product, Integer quantity, Double price) {
        this.id.setOrder(order);
        this.id.setProduct(product);
        this.quantity = quantity;
        this.price = price;
    }

    /**
     * Evita loop no JSON:
     * Order -> items -> order -> items...
     */
    @JsonIgnore
    public Order getOrder() {
        return id.getOrder();
    }

    public Product getProduct() {
        return id.getProduct();
    }

    /**
     * Regra de negócio simples:
     * subtotal = preço do item no momento da compra * quantidade.
     */
    public Double getSubTotal() {
        return price * quantity;
    }
}
