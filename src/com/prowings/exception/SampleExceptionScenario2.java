package com.prowings.exception;

public class SampleExceptionScenario2 {

	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		System.out.println("hello1");
		System.out.println("hello2");
		System.out.println("hello3");
		int res = 10;

		try 
		{
			System.out.println("inside try block!!");
			System.exit(0);
			res = 10/0;
		}
		catch (NullPointerException e) {
			
			System.out.println("inside arithmatic catch block!!");
		}
		finally
		{
			//close resource
			// Resourse clean up activity!! - because Guranteed execution 
			System.out.println("inside finally!!!");
		}
		
		System.out.println("hello4");
		System.out.println("hello5");
		System.out.println("main method ended!!");
		
	}

}
