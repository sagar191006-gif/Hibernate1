package com.example.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entity.Employee;

public class EmployeeMain {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Employee emp1 = new Employee("Sagar", 90000);
        session.save(emp1);
        
        Employee emp2 = new Employee("Diya", 65000);
        session.save(emp2);

        tx.commit();
        session.close();
        factory.close();

        System.out.println("Employee inserted successfully!");
    }
}
