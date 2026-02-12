package com.klu.main;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class ProductCRUD {

    public static void main(String[] args) {

        // --- INSERT ---
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(new Product("Laptop", "Gaming Laptop", 80000, 5));
        session.save(new Product("Mobile", "Android Phone", 25000, 10));
        session.save(new Product("Keyboard", "Mechanical Keyboard", 3000, 20));
        tx.commit();
        session.close();

        // --- RETRIEVE ---
        session = HibernateUtil.getSessionFactory().openSession();
        Product retrieved = session.get(Product.class, 2);
        System.out.println("Retrieved: " + retrieved);
        session.close();

        // --- UPDATE ---
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        Product toUpdate = session.get(Product.class, 1);
        if (toUpdate != null) {
            toUpdate.setPrice(75000);
            toUpdate.setQuantity(7);
            session.update(toUpdate);
        }
        tx.commit();
        session.close();

        // --- DELETE ---
        session = HibernateUtil.getSessionFactory().openSession();
        tx = session.beginTransaction();
        Product toDelete = session.get(Product.class, 3);
        if (toDelete != null) {
            session.delete(toDelete);
            System.out.println("Deleted product with ID 3");
        }
        tx.commit();
        session.close();

        HibernateUtil.shutdown();
    }
}
