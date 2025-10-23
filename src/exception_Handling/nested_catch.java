package exception_Handling;

public class nested_catch {

	public static void main(String[] args) {
		try {
			
			int a=10,b=0,c;
			c=a/b;
			System.out.println(c);
			
			try{
				int arr[]= {10,20,30,40};
				
				System.out.println(arr[5]);
				
			}catch(ArrayIndexOutOfBoundsException e) {
				System.out.println("array index put of box exception");
			}
			
			
		}catch(ArithmeticException n) {
			System.out.println("Arithmetic exception");
			
	}
		System.out.println("outer block");
	}
}

