package com.A1.example2.service;

import com.A1.example2.dto.FlightVO;
import java.util.List;

public interface FlightService {
    FlightVO saveFlight(FlightVO flightVO);
    FlightVO findByCode(String code);
    List<FlightVO> findByCarrier(String carrier);
    List<FlightVO> findByRoute(String source, String destination);
    List<FlightVO> findByPriceRange(Double min, Double max);
    List<FlightVO> listAllFlights();
    void deleteByCode(String code);
}