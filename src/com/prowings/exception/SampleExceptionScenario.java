package com.prowings.exception;

public class SampleExceptionScenario {
	
	public static void main(String[] args) {
		
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		System.out.println("hello");
		divide();
		System.out.println("hii");
		System.out.println("hii");
		System.out.println("hii");
		System.out.println("hii");
	}

	public static void divide() {
		System.out.println("inside divide method-start");

		int result = 0;
		try
		{
			//Risky code
			int[] nums = {10,20,30};
			result = nums[3]/0;
		}
		catch (ArithmeticException e) {
			//Code to handle exception
			System.out.println("Sorry!! We can not divide any number with zero!!!");
		}
		catch (ArrayIndexOutOfBoundsException e) {
			//Code to handle exception
			System.out.println("Array index invalid Occurred!!!");
		}
		catch (Exception e) {
			System.out.println("Sorry!! Some exception occurred!!!");
		}
		
		System.out.println("Division is : "+result);
		System.out.println("inside divide method-end");
	}

}
