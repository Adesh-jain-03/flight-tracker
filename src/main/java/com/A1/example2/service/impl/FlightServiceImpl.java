package com.A1.example2.service.impl;

import com.A1.example2.dto.FlightVO;
import com.A1.example2.model.Flight;
import com.A1.example2.repository.FlightRepository;
import com.A1.example2.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;

    private FlightVO convertToVO(Flight flight) {
        return new FlightVO(flight.getCode(), flight.getCarrier(), flight.getSource(), flight.getDestination(), flight.getCost());
    }

    private Flight convertToEntity(FlightVO vo) {
        Flight flight = new Flight();
        flight.setCode(vo.getCode());
        flight.setCarrier(vo.getCarrier());
        flight.setSource(vo.getSource());
        flight.setDestination(vo.getDestination());
        flight.setCost(vo.getCost());
        return flight;
    }

    @Override
    public FlightVO saveFlight(FlightVO flightVO) {
        Flight flight = convertToEntity(flightVO);
        return convertToVO(flightRepository.save(flight));
    }

    @Override
    public FlightVO findByCode(String code) {
        return flightRepository.findById(code)
                .map(this::convertToVO)
                .orElse(null);
    }

    @Override
    public List<FlightVO> findByCarrier(String carrier) {
        return flightRepository.findByCarrier(carrier).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<FlightVO> findByRoute(String source, String destination) {
        return flightRepository.findBySourceAndDestination(source, destination).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<FlightVO> findByPriceRange(Double min, Double max) {
        return flightRepository.findByCostBetween(min, max).stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public List<FlightVO> listAllFlights() {
        return flightRepository.findAll().stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteByCode(String code) {
        flightRepository.deleteById(code);
    }
}