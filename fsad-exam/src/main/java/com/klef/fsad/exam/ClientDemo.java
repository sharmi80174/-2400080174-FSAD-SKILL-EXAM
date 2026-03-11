package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT OPERATION
        Supplier s = new Supplier();
        s.setName("ABC Supplier");
        s.setDescription("Electronics Supplier");
        s.setDate(new Date());
        s.setStatus("Active");

        session.save(s);

        tx.commit();

        System.out.println("Supplier Record Inserted Successfully");

        session.close();
        sf.close();
    }
}