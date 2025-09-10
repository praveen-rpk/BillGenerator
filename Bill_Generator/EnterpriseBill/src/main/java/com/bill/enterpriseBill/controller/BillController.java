package com.bill.enterpriseBill.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
//
import com.bill.enterpriseBill.DTO.BillForm;
import com.bill.enterpriseBill.model.Bill;
import com.bill.enterpriseBill.service.BillService;
import com.bill.enterpriseBill.service.PdfService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;

import org.springframework.http.MediaType;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ContentDisposition;

@Controller
public class BillController {

	@Autowired
	private BillService billService;

	@Autowired
	private PdfService pdfService;

	// Show bill form
	@GetMapping("/home/bill")
	public String getBillPage(Model model) {
		model.addAttribute("billForm", new BillForm()); // to bind with Thymeleaf form
		return "bill";
	}

	// Handle form submission and save data to DB

	@PostMapping("/generate-bill")
	public String generateBill(@ModelAttribute("billForm") BillForm billForm) {
		Bill savedBill = billService.saveBill(billForm);
		return "redirect:/bill/pdf/" + savedBill.getId(); // Trigger PDF download
	}

	// Generate and return PDF
	@GetMapping("/bill/pdf/{id}")
	public ResponseEntity<byte[]> downloadBillPdf(@PathVariable Long id) {
		Bill bill = billService.getBillById(id);
		byte[] pdfBytes;
		try {
			pdfBytes = pdfService.generatePdf(bill);
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_PDF);
		headers.setContentDisposition(
				ContentDisposition.attachment().filename("invoice_" + bill.getInvoiceNumber() + ".pdf").build());

		return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
	}

}
