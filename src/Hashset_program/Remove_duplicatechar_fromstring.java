package Hashset_program;

import java.util.HashSet;
import java.util.Set;

public class Remove_duplicatechar_fromstring {

	public static void main(String[] args) {
		
	String str="welcome to japaan";
	String getUniqueValues="";
		
	Set<Character> result =new HashSet<Character>();
	
	for(char ch:str.toCharArray()) {
		
		result.add(ch);
	}
	System.out.println(result.toString());

	String result2="";
	for(char ch: result) {
		result2=result2+ch;
	}
	System.out.println(result2);
	}

}
