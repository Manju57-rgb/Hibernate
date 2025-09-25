package com.kodnest.hibernate_EmplyeeManagemnetSystem;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class App {

	public static SessionFactory factory = null;
	static Scanner sc = new Scanner(System.in);

	static {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
	public void addEmpolyee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the name and salary");
		String name = sc.next();
		int salary = sc.nextInt();
		Employee employee = new Employee(name, salary);
		session.persist(employee);
		transaction.commit();
		session.close();
	}

	@SuppressWarnings("removal")
	public Employee getEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the ID to fetch Employeee");
		Employee ref = session.get(Employee.class, sc.nextInt());
		System.out.println(ref);
		transaction.commit();
		session.close();
		return ref;

	}

	public void deleteEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("enter the id to update");
		Employee ref = getEmployee();
		if (ref != null) {
			session.remove(ref);
		} else {
			System.out.println("Employee not exists");
		}
		transaction.commit();
		session.close();
	}

	public void updateEmployee() {
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("enter the id to update");
		Employee ref = getEmployee();
		System.out.println("press-1 to update name");
		System.out.println("press-2 to update salary");
		// System.out.println("other number to skip");
		int choice = sc.nextInt();
		switch (choice) {
		case 1 -> {
			System.out.println("Enter the name");
			String name = sc.next();
			ref.setName(name);
			ref = session.merge("Employee", ref);
			System.out.println(ref);
		}
		case 2 -> {
			System.out.println("Enter the new salary");
			int salary = sc.nextInt();
			ref.setSalary(salary);
			ref = session.merge("Employee", ref);
			System.out.println(ref);
		}
		default -> {
			System.out.println("Wrong Choice try againg");
			updateEmployee();
		}
		}
		transaction.commit();
		session.close();
    }

	public static void main(String[] args) {
		App app = new App();
		System.out.println("Welcome to Employee Managament System");
		while (true) {
		System.out.println("Our menu");
		System.out.println("press-1 to  view the Employee");
		System.out.println("press-2 to  Add new Employee");
		System.out.println("press-3 to  Delete the Employee");
		System.out.println("press-4 to  Update the Employee");
		System.out.println("other number to stop");
		int choice = sc.nextInt();
		switch (choice) {
		case 1 -> {
			app.getEmployee();
		}
		case 2 -> {
			app.addEmpolyee();
		}

		case 3 -> {
			app.deleteEmployee();
		}
		case 4 -> {
			app.updateEmployee();
		}
		default -> {
			System.out.println("Thank for using employee managaement System");
			return;
		}
		}
	}
	}
}
