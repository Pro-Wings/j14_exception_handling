package com.prowings.exception;

public class ExSc2 {
	
	public static void main(String[] args) {
		
		try
		{
			System.out.println("inside try block!!");
			int x = 10/0;
		}
		catch (ArithmeticException e) {
			System.out.println("inside catch block!!");
		}
		catch (Exception e) {
			System.out.println("inside catch exception block!!");
		}
		finally
		{
			System.out.println("inside finally!!!");
		}
		
	}

}
