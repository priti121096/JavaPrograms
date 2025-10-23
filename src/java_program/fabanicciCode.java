package java_program;

public class fabanicciCode {

	public static void main(String[] args) {
		int n1=0;
		int n2=1;
		int n3=0;
		
		System.out.println(n1);
		System.out.println(n2);
		
		for(int i=3; i<=10; i++) {   //loop to iterate number 

			n3=n1+n2;
			System.out.println(n3);
			n1=n2;
			n2=n3;
			
			//find fabonicci series without using third variable
			
		}

	}

}
