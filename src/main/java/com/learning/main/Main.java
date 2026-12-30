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

		Student student = new Student("Sunil", "Male", 22);

		Address address1 = new Address("meerut", "UP");
		Address address2 = new Address("noida", "UP");
		Address address3 = new Address("gzb", "UP");
		Address address4 = new Address("ayodhya", "UP");
		
		address1.setStudent(student);
		address2.setStudent(student);
		address3.setStudent(student);
		address4.setStudent(student);

		

		List <Address> address=new ArrayList<>(); 
		address.add(address1);
		address.add(address2);
		address.add(address3);
		address.add(address4);

		
		student.setAddress(address);
				
		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		session.persist(student);
		
		session.persist(address1);
		session.persist(address2);
		session.persist(address3);
		session.persist(address4);

		
		
		transaction.commit();
		
		Student stud=session.find(Student.class, 1);
		
		System.out.println(stud);
		System.out.println(stud.getAddress());
		
		Address add1=session.find(Address.class,1);
		Address add2=session.find(Address.class,2);
		Address add3=session.find(Address.class,3);
		Address add4=session.find(Address.class,4);
		
		System.out.println(add1);
		System.out.println(add1.getStudent());
		
		System.out.println(add2);
		System.out.println(add2.getStudent());
		
		System.out.println(add3);
		System.out.println(add3.getStudent());

		System.out.println(add4);
		System.out.println(add4.getStudent());


		


	}
}
