package com.kodnest.thirdHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);
       
       //Hibernate steps
       
       //STEP 1 and 2 - load the configuration and create session factory
       SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
       
       //STEP 3 - open session
       Session session=factory.openSession();
       
       //STEP 4 - begin transaction
       Transaction transaction=session.beginTransaction();
       
       //STEP 5 - perform operation
       System.out.println("Enter the student id");
       Student obj=session.find(Student.class, scan.nextInt());
       
       if (obj != null) {
    	       session.remove(obj);
    	       System.out.println("Student object got deleted sucessfully");
    	       
       } else {
    	      System.out.println("Student does not exsist");
       }
       
       //STEP 6 - commit transaction
       transaction.commit();
       
       //STEP 7 - close session and session factory
       session.close();
       factory.close();
       
    }
}
