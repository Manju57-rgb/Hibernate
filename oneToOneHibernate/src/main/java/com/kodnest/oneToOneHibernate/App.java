package com.kodnest.oneToOneHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Street, city, state, pin_code");
		String street = sc.next();
		String city = sc.next();
		String state = sc.next();
		int pin_code = sc.nextInt();

		Address address = new Address(street, city, state, pin_code);
		System.out.println("Enter the name,email,phone");
		String name = sc.next();
		String email = sc.next();
		int phone = sc.nextInt();
		Student student1 = new Student(name, email, phone);
		student1.setAddr(address);
		SessionFactory factory = new Configuration().configure().buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		session.persist(transaction);
		transaction.commit();
		session.close();
		factory.close();
		sc.close();

    }
}
