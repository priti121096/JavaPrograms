package exception_Handling;

public class multiple_catch_block {

	public static void main(String[] args) {

		try {
			
			int a=10,b=2,c;
			c=a/b;
			System.out.println(c);
			
			int arr[]= {10,20,30,40};
			System.out.println(arr[5]);
			
			String str=null;
			str.toUpperCase(null);
			
			
		}catch(NumberFormatException n) {
			System.out.println("Number format exception");
			
		}catch(ArithmeticException a) {
			
			System.out.println("arithmetic exception");
			
			
		}catch(ArrayIndexOutOfBoundsException b) {
			System.out.println("array outof bound exception");
			
		}
		
		catch(Exception e) { //super class exception
			System.out.println("super class exception");
			
		}
		

	}

}
