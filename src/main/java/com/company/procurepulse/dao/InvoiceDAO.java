package com.company.procurepulse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.company.procurepulse.entity.Invoice;
import com.company.procurepulse.util.HibernateUtil;

public class InvoiceDAO {

    public void saveInvoice(Invoice i) {
        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(i);
            tx.commit();

            System.out.println("Invoice saved successfully");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}

