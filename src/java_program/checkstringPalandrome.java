package java_program;

public class checkstringPalandrome {

	public static void main(String[] args) {
		String str="madam";
		
		String revstr ="";
		
		for(int i=str.length()-1; i>=0; i--) {
			revstr=revstr+str.charAt(i);
			
		}
		System.out.println("reverse string" +revstr);
		
		//difference between == and .equals In Java, == compares object references (memory addresses), not the actual text inside the strings.
		//Even if the content is the same, two different String objects will give false when using ==.
		if(str.equals(revstr)) {
			System.out.println("string is palandrome" +revstr);
		
		}else {
			System.out.println("string is not palandrome" +revstr);
		}

	}

}
