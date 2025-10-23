package java_program;

public class reverseString {

	public static void main(String[] args) {
		
		String str = "Hello world";
		String revstr="";
		
		
		//using string concatenation method
		/*for(int i=str.length()-1;i>=0;i--) {
			
			revstr=revstr+str.charAt(i); //char at used to extract each character from string
		}
		System.out.println(revstr);
		*/
		
		//using char array
		/*char a[]=str.toCharArray();
		for(int i=a.length-1;i>=0;i--) {
			
			revstr=revstr+a[i];
			
		}
		System.out.println("reverse string using array"+revstr);
		
		*/
	
	
	StringBuffer sb=new StringBuffer(str);
	System.out.println("reverse string"+sb.reverse());
}
}
