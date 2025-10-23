package java_program;

public class findPrimenumberfrom_Array {

	public static void main(String[] args) {
		int[] arrnum = {2,6,7,11,100};
		//int count =0;     if we declare here then count will not reset after each number           
		
		for(int num:arrnum) { //assigning each value in num from array
			int count =0;    //count will reset for each number
			for(int i=2;i<=num/2;i++) {
				if(num%i==0) {
					
					count++;

				}
			}
			
			
			if(count==0){
				System.out.println("prime number");
				System.out.println(num);
			}else {
				
				System.out.println(num +"not a prime number");
			}
		
		}

	}
			

	}

