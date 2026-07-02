package com.example.invoicegen.service;

import com.example.invoicegen.model.Invoice;
import com.example.invoicegen.model.InvoiceItem;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class InvoicePdfService {

    public byte[] generatePdf(Invoice invoice) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try {
            Document document = new Document();

            PdfWriter.getInstance(document, outputStream);

            document.open();

            document.add(new Paragraph("INVOICE"));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Invoice Number: " + invoice.getInvoiceNumber()));
            document.add(new Paragraph("Customer Name: " + invoice.getCustomerName()));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Items:"));
            document.add(new Paragraph("------------------------------"));

            for (InvoiceItem item : invoice.getItems()) {
                document.add(new Paragraph(
                        item.getItemName()
                                + " Qty:" + item.getQuantity()
                                + " Price:" + item.getPrice()
                                + " Total:" + item.getTotal()
                ));
            }

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Subtotal: " + invoice.getSubtotal()));
            document.add(new Paragraph("Tax: " + invoice.getTax()));
            document.add(new Paragraph("Grand Total: " + invoice.getGrandTotal()));

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return outputStream.toByteArray();
    }
}