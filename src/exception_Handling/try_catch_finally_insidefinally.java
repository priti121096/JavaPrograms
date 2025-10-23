package exception_Handling;

public class try_catch_finally_insidefinally {

	public static void main(String[] args) {
		
		try {
			
			int a=10,b=0,c;
			c=a/b;
			System.out.println(c);
				
			}catch(ArithmeticException e) {
				System.out.println("arithmetic exception");
			}
			finally {
				
				try {
					String str=null;
					str.toUpperCase();
				}catch(NullPointerException e) {
					System.out.println("null pointer exception");
					
				}finally {
					System.out.println("finally block");
				}
				
				
				
			
		}
			
	}
	}


