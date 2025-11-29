package com.prowings.exception;

public class CheckedExDemo2 {
	
	public static void main(String[] args) 
	{
		System.out.println("main method started!!");
		
		Car originalCar = new Car(1000, "Audi", "Black");
		
		try
		{
			Car clonedCar = (Car) originalCar.clone();
			System.out.println(clonedCar);
		}
		catch(CloneNotSupportedException e)
		{
			System.out.println("Can not clone theobject!!!...Clone not supported ex occurred!! Check whether object is cloneable!");
		}
		
		
		System.out.println("main method ended!!");
	}


}
