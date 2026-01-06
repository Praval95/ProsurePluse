package com.company.procurepulse.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.company.procurepulse.entity.Employee;
import com.company.procurepulse.util.HibernateUtil;

public class EmployeeDAO {

    public void saveEmployee(Employee e) {
        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(e);
            tx.commit();

            System.out.println("Employee saved successfully");

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            ex.printStackTrace();
        }
    }
}
