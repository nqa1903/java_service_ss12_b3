package com.rikkeiedu.ss12_b3.service;

import com.rikkeiedu.ss12_b3.model.Order;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void getAllOrders_ReturnNonEmptyList() {

        List<Order> orders =
                orderService.getAllOrders();

        assertFalse(orders.isEmpty());
    }

    @Test
    void getOrderById_Found() {

        Order order =
                orderService.getOrderById(1L);

        assertEquals(
                "Laptop",
                order.getProduct()
        );
    }

    @Test
    void getOrderById_NotFound_ThrowException() {

        assertThrows(
                RuntimeException.class,
                () -> orderService.getOrderById(999L)
        );
    }

    @Test
    void addOrder_Success() {

        Order order =
                new Order(
                        null,
                        "Tran Van B",
                        "Mouse",
                        2,
                        400000.0
                );

        Order saved =
                orderService.addOrder(order);

        assertNotNull(saved.getId());
    }

    @Test
    void updateOrder_Success() {

        Order newOrder =
                new Order(
                        null,
                        "Updated",
                        "Keyboard",
                        1,
                        500000.0
                );

        Order updated =
                orderService.updateOrder(
                        1L,
                        newOrder
                );

        assertEquals(
                "Keyboard",
                updated.getProduct()
        );
    }

    @Test
    void deleteOrder_RemovesElement() {

        int before =
                orderService.getAllOrders().size();

        orderService.deleteOrder(1L);

        int after =
                orderService.getAllOrders().size();

        assertEquals(
                before - 1,
                after
        );
    }
}