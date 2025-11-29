package com.prowings.exception;

public class CheckedExDemo4 {
	
	public static void main(String[] args) 
	{
		System.out.println("main method started!!");

		try {
			Class carClass = Class.forName("Car.class");
		} 
		catch (ClassNotFoundException e) 
		{
			e.printStackTrace();
		}
		
		System.out.println("main method ended!!");
	}


}
