
package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Employee;

public class EmployeeDao {

    // INSERT
    public String InsertData(Employee e) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        ss.persist(e);

        tr.commit();
        ss.close();
        sf.close();

        return "Inserted ... !";
    }

    // DELETE
    public String deleteData(int id) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        Employee e = ss.get(Employee.class, id);

        if (e != null) {
            ss.remove(e);
            tr.commit();
            ss.close();
            sf.close();
            return "Deleted ... !";
        }

        tr.rollback();
        ss.close();
        sf.close();

        return "Employee not found!";
    }

    // UPDATE
    public String updateData(Employee e, int id) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Transaction tr = ss.beginTransaction();

        Employee emp = ss.get(Employee.class, id);

        if (emp != null) {

            emp.setName(e.getName());
            emp.setCity(e.getCity());
            emp.setExp(e.getExp());

            tr.commit();

            ss.close();
            sf.close();

            return "Updated ... !";
        }

        tr.rollback();
        ss.close();
        sf.close();

        return "Employee not found!";
    }

    // READ
    public Employee getData(int id) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();

        Employee e = ss.get(Employee.class, id);

        ss.close();
        sf.close();

        return e;
    }
}
