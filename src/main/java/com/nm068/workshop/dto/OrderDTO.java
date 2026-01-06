package com.nm068.workshop.dto;

import java.io.Serializable;
import java.time.Instant;

public class OrderDTO implements Serializable {

    private Long id;
    private Instant moment;
    private String status;

    public OrderDTO() {
    }

    public OrderDTO(Long id, Instant moment, String status) {
        this.id = id;
        this.moment = moment;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Instant getMoment() { return moment; }
    public void setMoment(Instant moment) { this.moment = moment; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
