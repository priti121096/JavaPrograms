package Wrapper_class;

import java.util.ArrayList;

public class Wrapper {

	//want to create data in onject format then we use wrpapper class
	//wrapper class used for data conersion-want to convert data from low to high/high to low
	//wrapper class is a special type of class created for every primitive data type
	
	//String, arraylist, hashset - is not wrapper class
	
	//wrapper class we used when
	//scenarion 1: to convert to String --> int, double, boolean, char
	//scenarion 2: to convert to int, double, boolean, char --> String
	
	//scenario 1: string --> int  Integer.parseInt(String value)
	//string --> double  Double.parseDouble(String value)
	//string --> double  Double.parseDouble(String value)
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s= "welcome";
		int sint = Integer.parseInt(s);
		
		ArrayList arr = new ArrayList();
	 ArrayList<Integer> arr1 = new ArrayList<Integer>(); //valid object
	//	ArrayList<Integer> arr = new ArrayList<Integer>();
		
		
		

	}

}
