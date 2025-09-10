package com.bill.enterpriseBill.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private String hsnOrSac;
    private int quantity;
    private BigDecimal rate;
    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(name = "bill_id")
    private Bill bill;
}
