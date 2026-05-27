package com.A1.example2.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;

import com.A1.example2.model.Flight;
import com.A1.example2.repository.FlightRepository;

@org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestFlightRepository {

    @Autowired
    private FlightRepository repo;

    @Test
    public void testFindByCodeInitial() {
        Optional<Flight> entity = repo.findById("6E-101");
        // Assumes your database initialization script adds an initial default flight entry
        if(entity.isPresent()) {
            assertEquals(entity.get().getCarrier(), "IndiGo");
        }
    }

    @Test
    @DisplayName("Test 1: Save Flight Test")
    @Order(1)
    public void testSave() {
        Flight flight = new Flight("6E-202", "IndiGo", "Delhi", "Mumbai", 4600.0);

        Flight savedEntity = repo.save(flight);
        assertNotNull(savedEntity);
    }

    @Test
    @Order(2)
    public void testFindById() {
        Optional<Flight> flight = repo.findById("6E-202");
        assertTrue(flight.isPresent());
    }

    @Test
    @Order(3)
    public void testFindAll() {
        List<Flight> flights = repo.findAll();
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(4)
    public void testFindByCarrier() {
        List<Flight> flights = repo.findByCarrier("IndiGo");
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(5)
    public void testFindBySourceAndDestination() {
        List<Flight> flights = repo.findBySourceAndDestination("Delhi", "Mumbai");
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(6)
    public void testFindByPriceRange() {
        List<Flight> flights = repo.findByPriceRange(4000.0, 5000.0);
        assertTrue(flights.size() > 0);
    }

    @Test
    @Order(7)
    public void testDelete() {
        repo.deleteById("6E-202");
        Optional<Flight> flight = repo.findById("6E-202");
        assertTrue(flight.isEmpty());
    }
}