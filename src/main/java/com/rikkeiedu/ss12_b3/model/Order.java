package com.rikkeiedu.ss12_b3.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    private Long id;
    private String customerName;
    private String product;
    private Integer quantity;
    private Double totalAmount;
}