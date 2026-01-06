package com.nm068.workshop.entities.pk;

import com.nm068.workshop.entities.Order;
import com.nm068.workshop.entities.Product;
import jakarta.persistence.Embeddable;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.io.Serializable;

/**
 * Chave composta do OrderItem.
 * Um item é identificado por (order_id, product_id).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class OrderItemPK implements Serializable {

    @ManyToOne
    private Order order;

    @ManyToOne
    private Product product;
}
