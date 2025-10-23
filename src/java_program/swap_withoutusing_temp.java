package java_program;

public class swap_withoutusing_temp {

	public static void main(String[] args) {
	
		//a=4 and b=3
		//a=a+b --> a= 7
		//b=a-b -->7-3=4=b
		//a=a-b --> 7-4 =3=b
		
		int a=4;
		int b=5;
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("values afetr swap" +a+ "and" +b);
	}

}
