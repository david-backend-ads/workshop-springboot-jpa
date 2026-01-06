package com.nm068.workshop.entities.enums;

/**
 * Define os estados possíveis de um pedido (Order).
 * Usar Enum evita valores inválidos (ex: "PAIDD", "Pago", etc.).
 */
public enum OrderStatus {
    WAITING_PAYMENT,
    PAID,
    SHIPPED,
    DELIVERED,
    CANCELED
}
