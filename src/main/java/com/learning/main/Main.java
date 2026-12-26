package com.learning.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.learning.configuration.HibernateConfiguration;
import com.learning.entity.Student;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		List<Student> list = new ArrayList<>();

		String name = null;
		int roll = 0;
		String gender = null;
		int age = 0;
//create
		char ch;
		do {
			System.out.println("Do you want to add a student?(Y/N)");
			ch = sc.next().charAt(0);

			if (ch == 'Y' || ch == 'y') {

				System.out.println("Enter the name: ");
				name = sc.next();

				System.out.println("Enter gender: ");
				gender = sc.next();

				System.out.println("Enter roll no: ");
				roll = sc.nextInt();

				System.out.println("Enter age: ");
				age = sc.nextInt();

				Student stud = new Student(roll, name, gender, age);

				list.add(stud);

			}
		} while (ch == 'Y' || ch == 'y');

		SessionFactory sessionFactory = HibernateConfiguration.getSessionFactory();

		Session session = sessionFactory.openSession();

		Transaction transaction = session.beginTransaction();

		try {

			for (Student stud : list) {
				session.persist(stud);
			}

	//		transaction.commit();

		} catch (Exception e) {
			e.printStackTrace();
		}

		// read

		System.out.println("Do you want to find a student(y/n):  ");
		char stud = sc.next().charAt(0);

		if (stud == 'y' || stud == 'Y') {
			Student student = session.find(Student.class, 18);
			System.out.println(student);

		}

		Query query = session.createQuery("from Student", Student.class);
	List lis = query.list();
		System.out.println(lis);

		
		//Update 
		MutationQuery update = session.createMutationQuery("update Student set name =:n where rollno=:i");
		update.setParameter("n", "Vinod");
		update.setParameter("i", 18);
		update.executeUpdate();
		
		//Delete
		MutationQuery delete = session.createMutationQuery("delete from Student where rollno=:i");
		delete.setParameter("i", 18);


		delete.executeUpdate();
		transaction.commit();
		
	}
}
