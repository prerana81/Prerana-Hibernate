package com.learning.hbn;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.learning.hbn.entity.Employee;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee emp = new Employee(1, "Mukesh", "m", 10000);

		// Configuration cfg = new Configuration().configure("hibernate.cfg.xml");

		// SessionFactory sessionFactory = cfg.buildSessionFactory();

		//Session session = sessionFactory.openSession();
		
		//Configuration cfg = new Configuration().configure();

		SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction tx = session.beginTransaction();

		session.persist(emp);
		tx.commit();

	}

}
