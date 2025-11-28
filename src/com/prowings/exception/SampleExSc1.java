package com.prowings.exception;

public class SampleExSc1 {
	
	public static void main(String[] args) {

		String s = "aaa";
		try
		{
			System.out.println("inside try block!!");
			s.charAt(10);
			int i = 10/0;
			System.out.println("hello");
		}
		catch(NullPointerException e)
		{
			System.out.println("Nullpointer exception occurred!!");
		}
		catch(StringIndexOutOfBoundsException e)
		{
			System.out.println("StringIndexOutOfBoundsExceptionoccurred!!");
			System.exit(0);
		}
		catch (Exception e) {
			System.out.println("inside catch block!!");
		}
		finally
		{
			System.out.println("inside finally block!!");
		}
		
	}

}
