package java_programs;

public class Array_prg2 {
	
	//convert array into string

	public static void main(String[] args) {
		
		String[] arr= {"mohan","john","priti","nita"};
		
		String finaloutput = "";
		
		for(String i:arr) {
			
			finaloutput=finaloutput+i;
			
		}
		
		System.out.println(finaloutput);
	}

}
