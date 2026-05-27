package com.A1.example2.test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willDoNothing;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.A1.example2.model.Flight;
import com.A1.example2.service.FlightService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(FlightController.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestFlightRestController {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FlightService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Flight flight1, flight2;

    @BeforeEach
    public void setUp() {
        flight1 = new Flight("6E-202", "IndiGo", "Delhi", "Mumbai", 4600.0);
        flight2 = new Flight("AI-301", "AirIndia", "Delhi", "Mumbai", 5500.0);
    }

    @Test
    @Order(1)
    public void testSaveFlight() throws Exception {
        given(service.save(any(Flight.class))).willReturn(flight1);

        ResultActions response = mockMvc.perform(post("/api/flights/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(flight1)));

        response.andExpect(status().isCreated());
    }

    @Test
    @Order(2)
    public void testFindByCode() throws Exception {
        given(service.findByCode(flight1.getCode())).willReturn(flight1);

        ResultActions response = mockMvc.perform(get("/api/flights/{code}", flight1.getCode()));
        response.andExpect(status().isOk());
    }

    @Test
    @Order(3)
    public void testFindAll() throws Exception {
        List<Flight> flights = Arrays.asList(flight1, flight2);
        given(service.list()).willReturn(flights);

        ResultActions response = mockMvc.perform(get("/api/flights"));
        response.andExpect(status().isOk());
    }

    @Test
    @Order(4)
    public void testFindByRoute() throws Exception {
        List<Flight> flights = Arrays.asList(flight1, flight2);
        given(service.findByRoute("Delhi", "Mumbai")).willReturn(flights);

        ResultActions response = mockMvc.perform(get("/api/flights/route")
                .param("source", "Delhi")
                .param("destination", "Mumbai"));
        response.andExpect(status().isOk());
    }

    @Test
    @Order(5)
    public void testFindByPriceRange() throws Exception {
        List<Flight> flights = Arrays.asList(flight1);
        given(service.findByPriceRange(4000.0, 5000.0)).willReturn(flights);

        ResultActions response = mockMvc.perform(get("/api/flights/price")
                .param("min", "4000.0")
                .param("max", "5000.0"));
        response.andExpect(status().isOk());
    }

    @Test
    @Order(6)
    public void testDelete() throws Exception {
        willDoNothing().given(service).deleteByCode(flight1.getCode());

        ResultActions response = mockMvc.perform(delete("/api/flights/{code}", flight1.getCode()));
        response.andExpect(status().isOk());
    }
}