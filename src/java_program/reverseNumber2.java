package java_program;

public class reverseNumber2 {

	public static void main(String[] args) {
		int num =123;
		String stringrevnum ="";
		
		String stringnum = Integer.toString(num); //convert num to string
		
		for (int i=stringnum.length()-1;i>=0;i--) {
			
			stringrevnum =stringrevnum+stringnum.charAt(i);
			
			
		}
		System.out.println("reverse string" +Integer.parseInt(stringnum)); //Integer.parseInt-covert string to int
		
		//if string contains char and trying to conver it ,it will throw exception number format exception
		System.out.println("reverse string" +Integer.parseInt("abc123"));
	}

}
