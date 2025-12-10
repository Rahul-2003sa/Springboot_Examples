package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Department.class)
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        try {
            // Create departments
            Department it = new Department("IT");
            Department hr = new Department("HR");

            // Create employees
            Employee e1 = new Employee("Rahul", 45000);
            Employee e2 = new Employee("Priya", 50000);
            Employee e3 = new Employee("Amit", 42000);

            // Assign employees to departments
            it.addEmployee(e1);
            it.addEmployee(e2);
            hr.addEmployee(e3);

            // Save departments (employees saved by cascade)
            session.persist(it);
            session.persist(hr);

            tx.commit();
            System.out.println("✔ Employees added into Departments successfully!");

        } finally {
            session.close();
            factory.close();
        }
    }
}
