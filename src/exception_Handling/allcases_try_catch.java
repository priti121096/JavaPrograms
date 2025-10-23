package exception_Handling;

public class allcases_try_catch {

	public static void main(String[] args) {
		
		//case 1- normal termination - no exception in try catch
		/*try {
			System.out.println("learn try catch");
			int a=10,b=2,c;
			c=a/b;
			System.out.println(c);
		}catch(ArithmeticException exception ) {
			
			System.out.println("exception occurs");
			
		}finally {
			System.out.println("subscribe");
		}
		*/
		//case 2- exception in try block
		
		try {
			System.out.println("learn try catch");
			int a=10,b=0,c;
			c=a/b;
			System.out.println(c);
		}catch(ArithmeticException exception ) {
			
			System.out.println("exception occurs");
			
		}finally {
			System.out.println("subscribe");
		}
		
		
		System.out.println("main method ended");	

	}
	
}


