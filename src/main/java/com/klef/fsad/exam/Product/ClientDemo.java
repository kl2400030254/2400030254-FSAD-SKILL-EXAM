package com.klef.fsad.exam.Product;


import java.lang.module.Configuration;
import java.util.Date;

import javax.transaction.Transaction;

import com.mysql.cj.Session;
import com.mysql.cj.xdevapi.SessionFactory;



public class ClientDemo {
	public static void main(String[] args) {
	try {
		Configuration con = Configuration().configure();
		SessionFactory sf = con.buildSessionFactory();
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		Product p1 = new Product();
        p1.setId(101);
        p1.setName("tejesh");
        p1.setDescription("Full stack apllication");
        //p1.setDate(new date());
        p1.setStatus("Successful");
        s.persist(p1);
        t.commit();
        //Saving the record as per record
        //update a record
       Product ob1 = new Product();
       ob1.setName("TEJESH");
       s.merge(ob1);
       t.commit();
       
		
		}
		catch(Exception e){
			System.out.println("Invalid Exception");
		}
	}
	

}
