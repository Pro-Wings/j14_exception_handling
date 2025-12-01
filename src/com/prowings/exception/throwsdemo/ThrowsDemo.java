package com.prowings.exception.throwsdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ThrowsDemo {
	
	public static void main(String[] args) {
		System.out.println("main method started!!");
		m1();
		System.out.println("main method ended!!");
	}

	public static void m1() {
		System.out.println("m1 method started!!");
		m2();
		System.out.println("m1 method ended!!");
	}

	public static void m2() {
		System.out.println("m2 method started!!");
		m3();
		System.out.println("m2 method ended!!");
	}

	public static void m3() {
		System.out.println("m3 method started!!");
		try
		{
			m4();
		} 
		catch (Exception e) //swallow 
		{
			//code to handle
			//log
			//rethrow
		}
		System.out.println("m3 method ended!!");
	}

	public static void m4() throws SQLException
	{
		System.out.println("m4 method started!!");

		//some risky code - that might throw some checked exception.
		
		Connection con = DriverManager.getConnection("");
		
		int res = 10/0;
		
		System.out.println("m4 method ended!!");
	}

}
