package com.kodnest.Product_Management;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ManageUser {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1 to ADD USER \n 2 to SEE USER DETAILS \n 3 to DELETE USER \n 4 to UPDATE USER");
		int choice = sc.nextInt();
		switch (choice) {
		case 1: {
			System.out.println("Enter Role : ");
			String role = sc.next();
			if(!role.equals("ADMIN") && !role.equals("CUSTOMER")) {
				System.out.println("Invalid Input .....");
			} else {
				role1 roletype = role1.valueOf(role.toUpperCase());
				System.out.println("Enter username: , password: , age: ");
				Role roleInput = new Role(sc.next(), sc.next(), sc.nextInt(), roletype);
				
				SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
				Session session = factory.openSession();
				Transaction transaction = session.beginTransaction();
				session.persist(roleInput);
				transaction.commit();
				session.close();
				factory.close();
			}
			break;
		}
		
		case 2: {
			System.out.println("Enter ID to SEE USER DETAILS....");
			int id = sc.nextInt();
			SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
			Session session = factory.openSession();
			Transaction transaction = session.beginTransaction();
			Role ref = session.get(Role.class, id);
			if(ref != null) {
				System.out.println();
				System.out.println("User details: ");
				System.out.println(ref);
			} else {
				System.out.println("You have Enter Wrong ID " + id);
			}
			
			transaction.commit();
			session.close();
			factory.close();
			break;
		}
			
		case 3: {
			System.out.println("Enter USER ID to DELETE: ");
			int id = sc.nextInt();
			SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
			Session session = factory.openSession();
			Transaction transaction = session.beginTransaction();
			Role ref = session.get(Role.class, id);
			if(ref != null) {
				session.remove(ref);
				System.out.println("USER DELETE successfully...");
			} else {
				System.out.println("User with ID " + id + " Not Found...");
			}		
			transaction.commit();
			session.close();
			factory.close();
			break;
		}
		
		case 4: {
			System.out.println("Enter ID to UPDATE USER ");
			int id = sc.nextInt();
			SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
			Session session = factory.openSession();
			Transaction transaction = session.beginTransaction();
			Role ref = session.get(Role.class, id);
			if(ref != null) {
				System.out.println("Enter Username, password, age, role");
				ref.setUsername(sc.next());
				ref.setPassword(sc.next());
				ref.setAge(sc.nextInt());
				ref.setRole(role1.valueOf(sc.next()));
				System.out.println("USER UPDATE successfully...");
			} else {
				System.out.println("User not found...");
			}
			transaction.commit();
			session.close();
			factory.close();
			break;
		}
		default:
			System.out.println("You have enter wrong input.." + choice);
			break;
		}

	}

}
