package com.nm068.workshop.services;

import com.nm068.workshop.dto.OrderDTO;
import com.nm068.workshop.entities.Order;
import com.nm068.workshop.repositories.OrderRepository;
import com.nm068.workshop.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    public List<OrderDTO> findAll() {
        List<Order> list = repository.findAll();
        return list.stream().map(this::toDTO).toList();
    }

    public OrderDTO findById(Long id) {
        Order entity = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return toDTO(entity);
    }

    private OrderDTO toDTO(Order order) {
        return new OrderDTO(
                order.getId(),
                order.getMoment(),
                order.getStatus().name()
        );
    }
}
