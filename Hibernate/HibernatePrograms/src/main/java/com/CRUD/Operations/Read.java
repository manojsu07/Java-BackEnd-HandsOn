package com.CRUD.Operations;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Read {

	public static void main(String[] args) {
		Scanner scn = new Scanner(System.in);
		// TODO Auto-generated method stub
		try {
			Configuration config = new Configuration();
			config.configure("hibernate.cfg.xml");
			
			SessionFactory factory = config.buildSessionFactory();
			
			Session session = factory.openSession();
			
			Transaction transaction = session.beginTransaction();
			
			System.out.print("Enter the Id of Employee: ");
			int id = scn.nextInt();
			
			Employee em = session.find(Employee.class, id);
			
			if(em != null) {
				System.out.println("\nEmployee Details of Id " + id);
				System.out.println("Name : " + em.getName());
				System.out.println("Age : " + em.getAge());
				System.out.println("Email : " + em.getEmail());
			} else {
				System.out.println("Invalid Id!");
			}
			
            transaction.commit();
        	session.close();
        	factory.close();
        	scn.close();
        	
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

}
