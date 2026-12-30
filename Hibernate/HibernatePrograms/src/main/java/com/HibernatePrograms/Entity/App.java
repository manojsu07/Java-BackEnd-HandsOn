package com.HibernatePrograms.Entity;

import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class App {
    public static void main(String[] args) {
    	try {
    		
    		//Loading the Configuration
        	Configuration config = new Configuration();
        	config.configure("hibernate.cfg.xml");
        	
        	//Create Session Factory
        	SessionFactory factory = config.buildSessionFactory();
        	
        	//Open Session
        	Session session = factory.openSession();
        	
        	//Begin Transaction 
        	Transaction transaction = session.beginTransaction();
        			
    		Employee emp = new Employee();
        	emp.setId(102);
        	emp.setName("Arun");
        	emp.setAge(25);
        	emp.setEmail("arun@gmail.com");
        	
        	session.persist(emp);
        	
        	transaction.commit();
        	
        	session.close();
        	factory.close();
    		
    	} catch(Exception e) {
    		e.printStackTrace();
    	}
    }
}


