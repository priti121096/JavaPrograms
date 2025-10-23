package java_program;

public class palindrome_Number {

	public static void main(String[] args) {
		
		int num= 123;
		int revnum =0;
		int digit =0;
		
		String str = String.valueOf(num);
		for(int i=str.length()-1; i>=0; i--) {
			
		digit=num%10;   //1
		System.out.println("digit" +digit);  //1
		revnum = revnum*10+digit; //0*10+1 = 1
		num=num/10;    // 121/10=12
		
		}
		System.out.println("reverse number" +revnum);
		
		if (str.equals(revnum)) {
			System.out.println(revnum +"palandrome number");
		}else {
			System.out.println(revnum +"is not palindrome");
		}
/*using while loop
		while(num>0) {
			digit=num%10;   //1
			revnum = revnum*10+digit; //0*10+1 = 1
			num=num/10; 
		}
		if (num==revnum) {
			System.out.println(revnum +"palandrome number");
		}else {
			System.out.println(revnum +"is not palindrome");
		}
	
*/
	}
}
