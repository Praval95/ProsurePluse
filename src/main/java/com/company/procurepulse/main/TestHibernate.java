package com.company.procurepulse.main;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.Session;

import com.company.procurepulse.dao.AuditLogDAO;
import com.company.procurepulse.dao.InvoiceDAO;
import com.company.procurepulse.dao.InvoiceLineDAO;
import com.company.procurepulse.dao.PaymentDAO;
import com.company.procurepulse.entity.*;
import com.company.procurepulse.util.HibernateUtil;

public class TestHibernate {

    public static void main(String[] args) {

        // ---------- FETCH EXISTING DATA ----------
        Session session = HibernateUtil.getSessionFactory().openSession();

        Vendor vendor = session.get(Vendor.class, 1L);
        Department dept = session.get(Department.class, 1L);
        Employee emp = session.get(Employee.class, 1L);

        session.close();

        // ---------- CREATE INVOICE ----------
        Invoice invoice = new Invoice();
        invoice.setInvoiceNo("INV-2026-002");
        invoice.setVendor(vendor);
        invoice.setDepartment(dept);
        invoice.setCreatedBy(emp);
        invoice.setAmount(new BigDecimal("120000"));
        invoice.setTaxAmount(new BigDecimal("21600"));
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setDueDate(LocalDate.now().plusDays(30));
        invoice.setStatus("APPROVED");

        new InvoiceDAO().saveInvoice(invoice);

        // ---------- ADD INVOICE LINE ----------
        InvoiceLine line = new InvoiceLine();
        line.setInvoice(invoice);
        line.setItemName("Network Switch");
        line.setQty(2);
        line.setUnitPrice(new BigDecimal("25000"));
        line.setLineTotal(new BigDecimal("50000"));

        new InvoiceLineDAO().saveLine(line);

        // ---------- RECORD PAYMENT ----------
        Payment payment = new Payment();
        payment.setInvoice(invoice);
        payment.setPaidAmount(new BigDecimal("50000"));
        payment.setPaidOn(LocalDateTime.now());
        payment.setMode("UPI");
        payment.setReferenceNo("UPI-REF-9001");

        new PaymentDAO().savePayment(payment);

        // ---------- AUDIT LOG ----------
        AuditLog log = new AuditLog();
        log.setEntityName("Invoice");
        log.setEntityId(invoice.getId());
        log.setAction("INVOICE_CREATED_AND_PAID");
        log.setActor("FINANCE");
        log.setAtTime(LocalDateTime.now());
        log.setRemarks("Invoice created with partial payment");

        new AuditLogDAO().saveLog(log);

        System.out.println("✅ FULL FLOW EXECUTED SUCCESSFULLY");
    }
}
