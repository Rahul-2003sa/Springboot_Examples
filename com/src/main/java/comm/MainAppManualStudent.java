package comm;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainAppManualStudent {

    public static void main(String[] args) {

        // Build SessionFactory using hibernate.cfg.xml and add annotated Student class
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")   // make sure this file is on the classpath or project root
                .addAnnotatedClass(Student.class)
                .buildSessionFactory();

        Session session = null;
        Transaction tx = null;

        try {
            session = factory.openSession();
            tx = session.beginTransaction();

            // Create sample students
            Student s1 = new Student(101, "Rahul", 22);
            Student s2 = new Student(102, "Priya", 21);
            Student s3 = new Student(103, "Amit", 23);

            // Save students (session.save or session.persist both work)
            session.save(s1);
            session.save(s2);
            session.save(s3);

            tx.commit();
            System.out.println("✅ 3 Students added successfully!");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("❌ Error while saving students:");
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
            factory.close();
        }
    }
}
