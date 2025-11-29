package com.prowings.exception;

public class CheckedExDemo5 {
	
	public static void main(String[] args) 
	{
		System.out.println("main method started!!");

		String number = "123";
		
		Integer num = Integer.parseInt(number);
		
		int multiplication = num*3;
		
		System.out.println(multiplication);
		
		
		String condition = "true";
		
		boolean con = Boolean.parseBoolean(condition);
		
		if(con)
		{
			System.out.println("Correct!!");
		}
		else
		{
			System.out.println("Incorrect!!");
		}
		
		
		System.out.println("main method ended!!");
	}


}
