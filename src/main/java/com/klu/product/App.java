package com.klu.product;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

    	SessionFactory factory = new Configuration()
    			.configure()
    			.buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // INSERT
        Product p1 = new Product("Laptop", "Dell i5", 55000, 10);
        Product p2 = new Product("Mobile", "Samsung", 20000, 20);

        session.save(p1);
        session.save(p2);

        System.out.println("Products inserted");

        // READ
        Product p = session.get(Product.class, 1);
        System.out.println("Product Name: " + p.getName());

        // UPDATE
        p.setPrice(60000);
        session.update(p);
        System.out.println("Product updated");

        // DELETE
        Product del = session.get(Product.class, 2);
        session.delete(del);
        System.out.println("Product deleted");

        tx.commit();

        session.close();
        factory.close();
    }
}