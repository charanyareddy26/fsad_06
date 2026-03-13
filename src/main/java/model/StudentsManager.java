package model;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class StudentsManager {

    // FROM clause
    public List<Students> fromClause() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        List<Students> slist =
                session.createQuery("FROM Students", Students.class).list();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return slist;
    }

    // SELECT clause
    public List<Students> selectClause() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        List<Students> slist =
                session.createQuery("SELECT S FROM Students S", Students.class).list();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return slist;
    }

    // WHERE clause
    public List<Students> whereClause() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        List<Students> slist =
                session.createQuery("FROM Students S WHERE S.sid = 1", Students.class)
                        .list();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return slist;
    }

    // Named parameters
    public List<Students> namedParameters() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        List<Students> slist =
                session.createQuery("FROM Students S WHERE S.sid = :sid", Students.class)
                        .setParameter("sid", 2)
                        .list();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return slist;
    }

    // Aggregate function: COUNT
    public String count() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        Long count =
                session.createQuery("SELECT count(S) FROM Students S", Long.class)
                        .getSingleResult();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return count.toString();
    }

    // Aggregate function: SUM of CGPA
    public String sumofCGPA() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        Double sum =
                session.createQuery("SELECT sum(S.cgpa) FROM Students S", Double.class)
                        .getSingleResult();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return sum.toString();
    }

    // Aggregate function: AVERAGE of CGPA
    public String avgofCGPA() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        Double avg =
                session.createQuery("SELECT avg(S.cgpa) FROM Students S", Double.class)
                        .getSingleResult();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return avg.toString();
    }

    // Aggregate function: MIN CGPA
    public String minCGPA() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        Double min =
                session.createQuery("SELECT min(S.cgpa) FROM Students S", Double.class)
                        .getSingleResult();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return min.toString();
    }

    // Aggregate function: MAX CGPA
    public String maxCGPA() throws Exception {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        Double max =
                session.createQuery("SELECT max(S.cgpa) FROM Students S", Double.class)
                        .getSingleResult();

        session.getTransaction().commit();
        session.close();
        factory.close();

        return max.toString();
    }
}
