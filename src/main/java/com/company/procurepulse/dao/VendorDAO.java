package com.company.procurepulse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.company.procurepulse.entity.Vendor;
import com.company.procurepulse.util.HibernateUtil;

public class VendorDAO {

    public void saveVendor(Vendor v) {
        Transaction tx = null;

        try (Session session = HibernateUtil
                .getSessionFactory()
                .openSession()) {

            tx = session.beginTransaction();
            session.persist(v);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
