package java_program;

public class primeNumber {

	public static void main(String[] args) {
		// number should have only 2 factors
		
		int num=10;
		int count =0;
		
		for(int i=2;i<=num;i++) {
			if(num%i==0) {
				
				count++;

			}
		}
			System.out.println(num +"is a prime number");
			if(count==2){
				System.out.println("prime number");
			}
		
		

	}

}
