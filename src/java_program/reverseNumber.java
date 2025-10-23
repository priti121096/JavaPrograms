package java_program;

public class reverseNumber {

	public static void main(String[] args) {
		
	int num = 123;
		
	int result=0;
		
	while(num>0) {
		int digit = num%10;	
		//System.out.println(digit);
		result=result*10+digit;
		//System.out.println("loops result" +num);
		num=num/10;
		
		
	}
	System.out.println("result" + result);

}
}
