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
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Vehicle v = new Vehicle();
        v.setName("Tesla Model S");
        v.setDescription("Electric Car");
        v.setDate(new Date());
        v.setStatus("Available");
        v.setType("Car");
        v.setPrice(85000);

        session.save(v);

        System.out.println("Vehicle Inserted Successfully");

        tx.commit();


        // UPDATE RECORD
        Transaction tx2 = session.beginTransaction();

        Vehicle vehicle = session.get(Vehicle.class,1);

        if(vehicle!=null)
        {
            vehicle.setName("Tesla Model X");
            vehicle.setStatus("Sold");

            session.update(vehicle);

            System.out.println("Vehicle Updated Successfully");
        }
        else
        {
            System.out.println("Vehicle Not Found");
        }

        tx2.commit();

        session.close();
        sf.close();
    }
}