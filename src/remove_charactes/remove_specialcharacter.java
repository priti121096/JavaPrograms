package remove_charactes;

public class remove_specialcharacter {

	public static void main(String[] args) {
		
	String str = "abcg1234%$%$%$%$";
	//replaceAll used to replace 
	//.replaceAll("delimeter","")
	
	//remove special character ['a-zA-Z']
	String result=str.replaceAll("[^a-zA-Z]","" ); //will remove all expect a-zA-Z
	
	System.out.println(result);
	
	//to get only char and number
	String result1=str.replaceAll("[a-zA-Z]","" );
	System.out.println(result1);
	
	//to get only special char
	String result4=str.replaceAll("[a-zA-Z0-9]","" );
	System.out.println(result4);
	
	//to get number only
	String result3=str.replaceAll("[^0-9]","" );
	System.out.println(result3);
	
	//remove all number/special char
	

	}

}
