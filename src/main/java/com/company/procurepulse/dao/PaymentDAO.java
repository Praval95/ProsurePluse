package com.company.procurepulse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.company.procurepulse.entity.Payment;
import com.company.procurepulse.util.HibernateUtil;

public class PaymentDAO {

    public void savePayment(Payment p) {
        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(p);
            tx.commit();

            System.out.println("Payment saved");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
