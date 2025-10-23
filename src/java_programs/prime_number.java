package java_programs;

public class prime_number {

	public static void main(String[] args) {
		int a[]= {6,4,5,7,8,9,3,45,667,888,9};
		
		for(int i=0;i<=a.length-1;i++) {
			for(int j=2;j<=i;j++) {
				
				int numberoffactor=0;
				if(a[i]%j==0) {
					numberoffactor=numberoffactor+1;
					break;
				}if(numberoffactor==0) {
					System.out.println("number is prime" +a[i]);
				}
			}
		
			
		}
			
			
		}
}
			

	

