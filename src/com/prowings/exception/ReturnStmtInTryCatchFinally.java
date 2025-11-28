package com.prowings.exception;

public class ReturnStmtInTryCatchFinally {
	
	public static void main(String[] args) {
		
		System.out.println("main method started!!");
		
		int result = addition(10,20);
		
		System.out.println("Result is : "+result);
		
		System.out.println("main method ended!!");
		
	}

	public static int addition(int i, int j) {
		
		try {
			i = j/0;
			return 100;
		}
		catch (Exception e) {
			
			return 200;
		}
		finally
		{
			return 300;
		}
		
	}

}
