package com.bill.enterpriseBill.service;


import com.bill.enterpriseBill.DTO.BillForm;
import com.bill.enterpriseBill.DTO.BillForm.ItemForm;
import com.bill.enterpriseBill.model.Bill;
import com.bill.enterpriseBill.model.Item;
import com.bill.enterpriseBill.repository.BillRepository;
import com.bill.enterpriseBill.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private ItemRepository itemRepository;

    public Bill saveBill(BillForm billForm) {
        // Convert DTO to Entity
        Bill bill = new Bill();
        bill.setReceiverDetails(billForm.getReceiverDetails());
        bill.setConsigneeDetails(billForm.getConsigneeDetails());
        bill.setInvoiceNumber(billForm.getInvoiceNumber());
        bill.setInvoiceDate(billForm.getInvoiceDate());
        bill.setDcNumber(billForm.getDcNumber());
        bill.setDcDate(billForm.getDcDate());
        bill.setPoNumber(billForm.getPoNumber());
        bill.setPoDate(billForm.getPoDate());
        bill.setDispatchedThrough(billForm.getDispatchedThrough());
        bill.setSubTotal(billForm.getSubTotal());
        bill.setCgst(billForm.getCgst());
        bill.setSgst(billForm.getSgst());
        bill.setIgst(billForm.getIgst());
        bill.setGrandTotal(billForm.getGrandTotal());
        bill.setTotalAmountInWords(billForm.getTotalAmountInWords());
        bill.setBankName(billForm.getBankName());
        bill.setBranchName(billForm.getBranchName());
        bill.setAccountNumber(billForm.getAccountNumber());
        bill.setIfscCode(billForm.getIfscCode());

        System.out.println("Saving Bill: " + bill.toString());
        
        // Save bill first to get generated ID
        Bill savedBill = billRepository.save(bill);

        	
        // Save associated items
        List<Item> itemEntities = new ArrayList<>();
        for (ItemForm itemForm : billForm.getItems()) {
            Item item = new Item();
            item.setDescription(itemForm.getDescription());
            item.setHsnOrSac(itemForm.getHsnOrSac());
            item.setQuantity(itemForm.getQuantity());
            item.setRate(itemForm.getRate());
            item.setAmount(itemForm.getAmount());
            item.setBill(savedBill); // link to parent bill
            itemEntities.add(item);
        }

        itemRepository.saveAll(itemEntities);
        return savedBill ;
    }
    public Bill getBillById(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bill not found with ID: " + id));
    }
}