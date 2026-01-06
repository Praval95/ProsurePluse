package com.company.procurepulse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.company.procurepulse.entity.Department;
import com.company.procurepulse.util.HibernateUtil;

public class DepartmentDAO {

    public void saveDepartment(Department d) {
        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(d);
            tx.commit();

            System.out.println("Department saved successfully");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
