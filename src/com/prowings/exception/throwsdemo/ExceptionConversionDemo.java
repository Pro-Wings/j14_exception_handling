package com.prowings.exception.throwsdemo;

public class ExceptionConversionDemo {
	
	
	public static void main(String[] args) throws Exception {
		
		System.out.println("main started!!");
		
		try 
		{
			System.out.println("occurred some exception!!");
			int res = 10/0;
		}
		catch (Exception e) {
			
			System.out.println("converting NPE into Arithmatic");
			//wrapping one ex into another
			
//			throw new InvalidVoterException(e);
			
			System.out.println("Exception occurred : "+e);
			
			throw e;  //rethrowing an cached exception
			
		}
		
		
	}

}
