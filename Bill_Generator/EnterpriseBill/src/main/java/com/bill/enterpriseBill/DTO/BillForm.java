package com.bill.enterpriseBill.DTO;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class BillForm {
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

    private List<ItemForm> items;

    @Data
    public static class ItemForm {
        private String description;
        private String hsnOrSac;
        private int quantity;
        private BigDecimal rate;
        private BigDecimal amount;
    }
}