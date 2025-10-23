package remove_charactes;

import java.util.Scanner;

public class title_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a string: ");
		String input= sc.nextLine();
		String result=""
;		//welCOME to jAVA --> convert first char to uppercase
		
	String[] lowercase = input.toLowerCase().split(" ");
	//System.out.println("lowercase" +lowercase);
	
	for(String word:lowercase) {
		
		//result=result+word.substring(0,1).toUpperCase()+word.substring(1)+" ";
		//using character class method
		result=result+Character.toUpperCase(word.charAt(0))+word.substring(1)+" ";
	}
	System.out.println(result);
	}

}
