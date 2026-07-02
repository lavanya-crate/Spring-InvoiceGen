package com.example.invoicegen.controller;

import com.example.invoicegen.model.Invoice;
import com.example.invoicegen.service.InvoicePdfService;
import com.example.invoicegen.service.InvoiceService;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {
    private final InvoiceService service;
    private final InvoicePdfService pdfService;

    public InvoiceController(InvoiceService service, InvoicePdfService pdfService) {
        this.service = service;
        this.pdfService = pdfService;
    }

    @PostMapping
    public Invoice generate(@RequestBody Invoice invoice) {
        return service.generateInvoice(invoice);
    }

    @GetMapping
    public List<Invoice> getAll() {
        return service.getAllInvoices();
    }

    @GetMapping("/{id}")
    public Invoice getById(@PathVariable String id) {
        return service.getInvoiceById(id);
    }

    @PutMapping("/{id}")
    public Invoice updateInvoice(@PathVariable String id,
                                 @RequestBody Invoice invoice) {
        return service.updateInvoice(id, invoice);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        return service.deleteInvoice(id);
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable String id) {

        Invoice invoice = service.getInvoiceById(id);

        if (invoice == null) {
            return ResponseEntity.notFound().build();
        }

        byte[] pdf = pdfService.generatePdf(invoice);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=invoice.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
