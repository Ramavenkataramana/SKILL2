package com.klu.HibernateProductCRUD;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.klu.entity.Product;
import com.klu.util.HibernateUtil;

public class App {
    public static void main(String[] args) {

        // --- INSERT PRODUCTS ---
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            session.save(new Product("Laptop", "Gaming Laptop", 80000, 5));
            session.save(new Product("Mobile", "Android Phone", 25000, 10));
            session.save(new Product("Keyboard", "Mechanical Keyboard", 3000, 20));

            tx.commit();
            System.out.println("Products inserted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- RETRIEVE A PRODUCT ---
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Product retrieved = session.get(Product.class, 2);
            if (retrieved != null) {
                System.out.println("Retrieved: " + retrieved);
            } else {
                System.out.println("Product with ID 2 not found.");
            }
        }

        // --- UPDATE A PRODUCT ---
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Product toUpdate = session.get(Product.class, 1);
            if (toUpdate != null) {
                toUpdate.setPrice(75000);
                toUpdate.setQuantity(7);
                // No need to call session.update(toUpdate) because it's already managed
                System.out.println("Updated: " + toUpdate);
            } else {
                System.out.println("Product with ID 1 not found.");
            }

            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- DELETE A PRODUCT ---
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();

            Product toDelete = session.get(Product.class, 3);
            if (toDelete != null) {
                session.delete(toDelete);
                System.out.println("Deleted product with ID 3");
            } else {
                System.out.println("Product with ID 3 not found.");
            }

            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- SHUTDOWN HIBERNATE ---
        HibernateUtil.shutdown();
    }
}

