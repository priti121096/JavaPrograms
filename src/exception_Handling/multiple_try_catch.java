package exception_Handling;


public class multiple_try_catch {

	public static void main(String[] args) {
		try {
			
			int a=10,b=0,c;
			c=a/b;
			
		}catch(ArithmeticException e) {
			System.out.println("aitemtic exception occurs");
		}
	try {
	
		int a[]= {10,20,30,40};
		System.out.println(a[2]);
		
			
		}catch(ArrayIndexOutOfBoundsException a) {
		System.out.println("arry size is 4");
		}

	}

}
