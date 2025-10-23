package java_program;

public class reverseWordfromstring {
	
	public static void main(String[] args){
		
	
	String str ="Welcome To Selenium";
	
	//output= emocleW oT muineleS
	//split word
	//take every word and split
	//add all word into string again
	//print
	
	String revstr=" ";
	String[] wordstring=str.split(" ");
	
	
	for(String word:wordstring) {  //each word from string takes in word
		
		String revword=""; 
		
		for(int i=word.length()-1;i>=0;i--) { //loop start to select each char
			
			revword =revword+word.charAt(i); //each char added to revword
			
		}
		revstr=revstr+revword+" "; //each rev word added to string
		
	}
	System.out.println(revstr); //print
	}

}
