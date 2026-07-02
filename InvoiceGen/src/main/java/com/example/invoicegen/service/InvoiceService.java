package com.example.invoicegen.service;

import com.example.invoicegen.model.Invoice;
import com.example.invoicegen.model.InvoiceItem;
import com.example.invoicegen.repository.InvoiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceService {
    private final InvoiceRepository repository;

    public InvoiceService(InvoiceRepository repository) {
        this.repository = repository;
    }

    public Invoice generateInvoice(Invoice invoice) {

        double subtotal = 0;

        List<InvoiceItem> items = invoice.getItems();

        for (InvoiceItem item : items) {

            double total = item.getQuantity() * item.getPrice();
            item.setTotal(total);

            subtotal += total;
        }

        double tax = subtotal * 0.18;
        double grandTotal = subtotal + tax;

        invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());
        invoice.setSubtotal(subtotal);
        invoice.setTax(tax);
        invoice.setGrandTotal(grandTotal);

        return repository.save(invoice);
    }

    public List<Invoice> getAllInvoices() {
        return repository.findAll();
    }

    public Invoice getInvoiceById(String id) {
        return repository.findById(id).orElse(null);
    }

    public Invoice updateInvoice(String id, Invoice updatedInvoice) {

        Invoice existingInvoice = repository.findById(id).orElse(null);

        if (existingInvoice == null) {
            return null;
        }

        double subtotal = 0;

        for (InvoiceItem item : updatedInvoice.getItems()) {
            double total = item.getQuantity() * item.getPrice();
            item.setTotal(total);
            subtotal += total;
        }

        double tax = subtotal * 0.18;
        double grandTotal = subtotal + tax;

        existingInvoice.setCustomerName(updatedInvoice.getCustomerName());
        existingInvoice.setItems(updatedInvoice.getItems());
        existingInvoice.setSubtotal(subtotal);
        existingInvoice.setTax(tax);
        existingInvoice.setGrandTotal(grandTotal);

        return repository.save(existingInvoice);
    }

    public String deleteInvoice(String id) {
        repository.deleteById(id);
        return "Deleted invoice: " + id;
    }
}
