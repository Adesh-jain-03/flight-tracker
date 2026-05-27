package com.A1.example2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "flights")
public class Flight {

    @Id
    private String code;
    private String carrier;
    private String source;
    private String destination;
    private Double cost;

    public Flight() {}

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getCarrier() { return carrier; }
    public void setCarrier(String carrier) { this.carrier = carrier; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }
}