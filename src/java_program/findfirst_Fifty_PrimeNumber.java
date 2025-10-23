package java_program;

public class findfirst_Fifty_PrimeNumber {

	public static void main(String[] args) {
		
		//int num=2;
		
		int counter=0;
		
		for (int i=2; i<=600; i++) {
			int count=0;
			for(int j=2; j<=i/2; j++) {
				if(i%j==0) {
					count++;
					
				}
			}
				if(count==0) {
					System.out.print(i +" ");
					counter++;
				}
			if(counter==100) {
				break;
			}
		}
	
		

	}

}
