package com.nm068.workshop.repositories;

import com.nm068.workshop.entities.OrderItem;
import com.nm068.workshop.entities.pk.OrderItemPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemPK> {
}
