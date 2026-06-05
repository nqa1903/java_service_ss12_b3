package com.rikkeiedu.ss12_b3.controller;

import com.rikkeiedu.ss12_b3.model.Order;
import com.rikkeiedu.ss12_b3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<Order>> getAll() {

        return ResponseEntity.ok(
                orderService.getAllOrders()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable Long id) {

        try {

            return ResponseEntity.ok(
                    orderService.getOrderById(id)
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(
                    HttpStatus.NOT_FOUND
            ).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<Order> add(
            @RequestBody Order order) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.addOrder(order));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody Order order) {

        try {

            return ResponseEntity.ok(
                    orderService.updateOrder(
                            id,
                            order
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.status(
                    HttpStatus.NOT_FOUND
            ).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id) {

        try {

            orderService.deleteOrder(id);

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {

            return ResponseEntity.status(
                    HttpStatus.NOT_FOUND
            ).body(e.getMessage());
        }
    }
}