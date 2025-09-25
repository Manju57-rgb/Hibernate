package com.kodnest.secondHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
		// hibernate steps
    	
    	//Configuration configuration = new Configuration);
    	//configuration.configure("hibernate.cfg.xml");
    	//SessionFactory factory1=configuration.buildSessionFactoryO; /
    	SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		// Scanner =new Scanner (System. in);
    	System.out.println( "Enter emp id to fetch");

		@SuppressWarnings("removal")
		Student s = session.get(Student.class, 2);
		System.out.println(s);
    	transaction.commit();
    	session. close();
    	factory.close();
    }
}
