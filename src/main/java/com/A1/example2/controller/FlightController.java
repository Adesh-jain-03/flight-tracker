package com.A1.example2.controller;

import com.A1.example2.dto.FlightVO;
import com.A1.example2.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
@CrossOrigin(origins = "*") 
public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping
    public ResponseEntity<FlightVO> createFlight(@RequestBody FlightVO flightVO) {
        return ResponseEntity.ok(flightService.saveFlight(flightVO));
    }

    @GetMapping("/{code}")
    public ResponseEntity<FlightVO> getFlightByCode(@PathVariable String code) {
        FlightVO flight = flightService.findByCode(code);
        return flight != null ? ResponseEntity.ok(flight) : ResponseEntity.notFound().build();
    }

    @GetMapping("/carrier/{carrier}")
    public ResponseEntity<List<FlightVO>> getFlightsByCarrier(@PathVariable String carrier) {
        return ResponseEntity.ok(flightService.findByCarrier(carrier));
    }

    @GetMapping("/route")
    public ResponseEntity<List<FlightVO>> getFlightsByRoute(
            @RequestParam String source, 
            @RequestParam String destination) {
        return ResponseEntity.ok(flightService.findByRoute(source, destination));
    }

    @GetMapping("/price")
    public ResponseEntity<List<FlightVO>> getFlightsByPriceRange(
            @RequestParam Double min, 
            @RequestParam Double max) {
        return ResponseEntity.ok(flightService.findByPriceRange(min, max));
    }

    @GetMapping
    public ResponseEntity<List<FlightVO>> getAllFlights() {
        return ResponseEntity.ok(flightService.listAllFlights());
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<String> deleteFlight(@PathVariable String code) {
        flightService.deleteByCode(code);
        return ResponseEntity.ok("Flight with code " + code + " deleted successfully.");
    }
}