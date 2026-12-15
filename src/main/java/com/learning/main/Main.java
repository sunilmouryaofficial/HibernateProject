package com.learning.main;

import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Student;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


 public class Main {
	
	
	public static void main(String[] args) {

		Student stud=new Student(1, "java", "male", 5000);
		
		
		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();
		
		Session session=sessionFactory.openSession();
		
		session.persist(stud);
		
		session.beginTransaction().commit();
        
	}
}
