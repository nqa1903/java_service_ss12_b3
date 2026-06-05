package com.rikkeiedu.ss12_b3.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rikkeiedu.ss12_b3.model.Order;
import com.rikkeiedu.ss12_b3.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllOrders()
            throws Exception {

        when(orderService.getAllOrders())
                .thenReturn(
                        List.of(
                                new Order(
                                        1L,
                                        "A",
                                        "Laptop",
                                        1,
                                        1000.0
                                )
                        )
                );

        mockMvc.perform(
                        get("/api/orders")
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$[0].id")
                                .value(1)
                );
    }

    @Test
    void testGetOrderByIdFound()
            throws Exception {

        when(orderService.getOrderById(1L))
                .thenReturn(
                        new Order(
                                1L,
                                "A",
                                "Laptop",
                                1,
                                1000.0
                        )
                );

        mockMvc.perform(
                        get("/api/orders/1")
                )
                .andExpect(status().isOk());
    }

    @Test
    void testGetOrderByIdNotFound()
            throws Exception {

        when(orderService.getOrderById(99L))
                .thenThrow(
                        new RuntimeException(
                                "Order not found"
                        )
                );

        mockMvc.perform(
                        get("/api/orders/99")
                )
                .andExpect(status().isNotFound());
    }

    @Test
    void testAddOrder()
            throws Exception {

        Order order =
                new Order(
                        1L,
                        "A",
                        "Laptop",
                        1,
                        1000.0
                );

        when(orderService.addOrder(
                org.mockito.ArgumentMatchers.any()
        )).thenReturn(order);

        mockMvc.perform(
                        post("/api/orders")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper.writeValueAsString(order)
                                )
                )
                .andExpect(status().isCreated())
                .andExpect(
                        jsonPath("$.id")
                                .value(1)
                );
    }
}