package com.prowings.exception;

public class NestedTryCatch {
	
	public static void main(String[] args) {
		
		int res = 0;
		try
		{
			System.out.println("inside outer try!!");
			res = 10/0;
			try 
			{
				System.out.println("inside inner try!!");
				res = 10/0;
			}
			catch (NullPointerException e) {
				System.out.println("inside inner-catch-ArithmaticEx");
			}
			finally
			{
				System.out.println("inside inner finally!!!");
			}
			
		}
		catch (ArithmeticException e) {
			System.out.println("inside outer-catch-ArithmaticEx");
		}
		finally
		{
			System.out.println("inside outer finally!!!");
		}
	}

}
