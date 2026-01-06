package com.company.procurepulse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.company.procurepulse.entity.InvoiceLine;
import com.company.procurepulse.util.HibernateUtil;

public class InvoiceLineDAO {

    public void saveLine(InvoiceLine line) {
        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(line);
            tx.commit();

            System.out.println("Invoice line saved");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
