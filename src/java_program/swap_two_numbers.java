package java_program;

public class swap_two_numbers {

	public static void main(String[] args) {
//let assume a= 3, b=5 so we want swap it a=5 and b=3
		int a=5;
		int b=3;
		int temp=0;
		
		temp =a; //5 stores in temp variable temp <- 5
		a=b; //b value store in a a=3
		b=temp; //temp value store in b, b <- temp
		
		System.out.println("value of a" +a);
		System.out.println("value of b" +b);
				

	}

}
