package com.company.procurepulse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.company.procurepulse.entity.AuditLog;
import com.company.procurepulse.util.HibernateUtil;

public class AuditLogDAO {

    public void saveLog(AuditLog log) {
        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(log);
            tx.commit();

            System.out.println("Audit log saved");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
