package remove_charactes;

public class CountWordFromString {

	public static void main(String[] args) {
		String str="Welcome to My World";
		
		String[] splitstring = str.split(" ");
		int count =0;
		for(String word: splitstring) {
			count++;
		}

		System.out.println(count);
		
		//method 2- 
		int count1=1;
		for(int i=0;i<str.length()-1;i++) {
			if((str.charAt(i)==' ') && (str.charAt(i+1)!=' ')){
				count1++;
			}
			
		}
		System.out.println("found count using method 2: " +count1);
	}

}
