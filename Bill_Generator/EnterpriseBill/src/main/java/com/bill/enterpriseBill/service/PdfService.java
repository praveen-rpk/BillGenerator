package com.bill.enterpriseBill.service;


import com.bill.enterpriseBill.model.Bill;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

@Service
public class PdfService {

    private final SpringTemplateEngine templateEngine;

    public PdfService(SpringTemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generatePdf(Bill bill) throws Exception {
        // Step 1: Prepare Thymeleaf context
        Context context = new Context();
        context.setVariable("bill", bill); // send the Bill object to template

        // Step 2: Render Thymeleaf template into HTML
        String htmlContent = templateEngine.process("invoice-pdf", context);
        htmlContent = htmlContent.replaceAll("&(?![a-zA-Z]{2,6};|#\\d{2,5};)", "&amp;");
       
        System.out.println("===== Rendered HTML Start =====");
        System.out.println(htmlContent);
        System.out.println("===== Rendered HTML End =====");

        // Step 3: Convert HTML to PDF using Flying Saucer
        try (ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(htmlContent, null);
            builder.toStream(os);
            builder.run();
            return os.toByteArray();
        }catch (Exception e) {
            throw new RuntimeException("Failed to generate PDF", e);
        }
    }
}
