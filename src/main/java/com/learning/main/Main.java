package com.learning.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Address;
import com.learning.entity.Student;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class Main {

	public static void main(String[] args) {

		Student student = new Student("harsh", "Male", 26);

		Address address = new Address("Noida", "UP");
		
		student.setAddress(address);
		address.setStudent(student);
		
		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		session.persist(student);
		session.persist(address);
		
		transaction.commit();
		
		System.out.println(session.find(Student.class, 1));
		System.out.println(student.getAddress());
		
		System.out.println(session.find(Address.class, 1));
		System.out.println(address.getStudent());

	}
}
