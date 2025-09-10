package com.bill.enterpriseBill.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String receiverDetails;
    private String consigneeDetails;

    private String invoiceNumber;
    private String invoiceDate;
    private String dcNumber;
    private String dcDate;

    private String poNumber;
    private String poDate;
    private String dispatchedThrough;

    private BigDecimal subTotal;
    private BigDecimal cgst;
    private BigDecimal sgst;
    private BigDecimal igst;
    private BigDecimal grandTotal;

    private String totalAmountInWords;

    private String bankName;
    private String branchName;
    private String accountNumber;
    private String ifscCode;

    @OneToMany(mappedBy = "bill", cascade = CascadeType.ALL)
    private List<Item> items;
}
