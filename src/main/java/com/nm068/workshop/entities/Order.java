package com.nm068.workshop.entities;

import com.nm068.workshop.entities.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "tb_order")
public class Order implements Serializable {

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Instant guarda data/hora em UTC.
     */
    private Instant moment;

    /**
     * Enum armazenado como STRING no banco (recomendado).
     */
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    /**
     * Muitos pedidos podem pertencer a um único usuário (cliente).
     */
    @ManyToOne
    @JoinColumn(name = "client_id")
    private User client;

    /**
     * Um pedido possui vários itens.
     * mappedBy = "id.order" porque OrderItem usa chave composta (OrderItemPK).
     */
    @OneToMany(mappedBy = "id.order")
    private Set<OrderItem> items = new HashSet<>();

    /**
     * Um pedido pode ter (ou não) um pagamento.
     * cascade = ALL para persistir Payment junto quando salvar Order.
     */
    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;

    public Order(Long id, Instant moment, OrderStatus status, User client) {
        this.id = id;
        this.moment = moment;
        this.status = status;
        this.client = client;
    }


}
