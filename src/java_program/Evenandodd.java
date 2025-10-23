package java_program;

public class Evenandodd {

	public static void main(String[] args) {
		
		//int num=3;
		
		System.out.print("Even numbers: ");
		for(int num=1;num<=50;num++) {
		if(num%2==0) {
			
			System.out.print(num+" ");
			
		}
		
		}
		System.out.print("\nOdd numbers: ");
        for(int num1 = 1; num1 <= 50; num1++) {
            if(num1 % 2 != 0) {
                System.out.print(num1 + " ");
            }
		
		}
	}

}
