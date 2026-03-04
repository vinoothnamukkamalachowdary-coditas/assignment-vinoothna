package com.example.EmployeProject.Repository;

import com.example.EmployeProject.Entity.Employe;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeRepository {

    @Autowired
    private SessionFactory sessionFactory;
    private Object Restrictions;

    public List<Employe> getstaffdata() {
        Session session = sessionFactory.openSession();
        return session.createQuery("FROM Employe", Employe.class).getResultList();
    }

    public Employe saveEmployee(Employe employe) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.save(employe);
        transaction.commit();
        return employe;


    }

    public List<Employe> getExperience() {
        Session session = sessionFactory.openSession();
        return session.createQuery("FROM Employe e WHERE e.experience BETWEEN :minYears AND :maxYears", Employe.class)
                .setParameter("minYears", 10)
                .setParameter("maxYears", 20)
                .getResultList();
    }

    public List<Employe> getSalary() {
        Session session = sessionFactory.openSession();
        return session.createQuery("FROM Employe e where e.salary > : amount", Employe.class).setParameter("amount", 20000).getResultList();
    }

    public List<Employe> getMaxSalary() {
        Session session = sessionFactory.openSession();
        List<Employe> employes = session.createQuery("FROM Employe e WHERE e.salary = (SELECT MAX(salary) FROM Employe)", Employe.class).getResultList();
        return employes;
    }

    public List<Employe> getMinExperience() {
        Session session = sessionFactory.openSession();
        List<Employe> emp = session.createQuery("FROM Employe e WHERE e.experience = (SELECT MIN(experience) FROM Employe)", Employe.class).getResultList();
        return emp;
    }

    public List<Employe> getTrainer() {
        Session session = sessionFactory.openSession();
        //String trainer;
        List<Employe> empl = session.createQuery("FROM Employe e WHERE e.profile = :profile", Employe.class).setParameter("profile", "trainer").getResultList();
        return empl;
    }

    public List<Employe> getNotTrainer() {
        Session session = sessionFactory.openSession();
        List<Employe> list = session.createQuery("FROM Employe e WHERE e.profile <> :profile", Employe.class)
                .setParameter("profile", "Trainer")
                .getResultList();
        return list;
    }

    public Employe updateSalary() {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        Employe employe = session.get(Employe.class,4);
        if(employe!=null){
            employe.setSalary(80000);
            session.update(employe);
            transaction.commit();
        }
        return employe;

    }
}