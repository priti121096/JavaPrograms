package exception_Handling;

import java.text.NumberFormat;

public class Try_catch_block {

	public static void main(String[] args) {
		String str = "123";
		try {
			int a = Integer.parseInt(str); //number format exception
			System.out.println(a);
			
		}catch(NumberFormatException e) {
			System.out.println("string cannot be converted in int-exception occur terminate program");
		}
		
		System.out.println("main method ended");

	}

}
