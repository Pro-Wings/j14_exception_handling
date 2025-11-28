package com.prowings.exception;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CheckedExDemo {
	
	public static void main(String[] args) throws SQLException {
		System.out.println("main method started!!");
		m1();
		System.out.println("main method ended!!");
	}

	public static void m1() throws SQLException {
		System.out.println("m1 method started!!");
		m2();
		System.out.println("m1 method ended!!");
	}

	public static void m2() throws SQLException 
	{
		System.out.println("m2 method started!!");
		Connection con = DriverManager.getConnection("");
		System.out.println("m2 method ended!!");
		
	}

}
