package remove_charactes;

public class sumofwholedigit {

	public static void main(String[] args) {
		String str ="12Mohan30raj$$$%%80sam";
		int result=0;
		String[] splitstring =str.split("\\D+");
		
		for(String num:splitstring) {
			
			result+=Integer.parseInt(num); //Integer.parseInt() in Java is a static method used to convert a String into a primitive int.
		}
		System.out.println(result);
	}

}
