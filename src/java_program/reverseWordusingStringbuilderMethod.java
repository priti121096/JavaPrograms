package java_program;

public class reverseWordusingStringbuilderMethod {

	public static void main(String[] args) {
		String str = "Welcome To selenium and Java";
		
		String wordtoreverse ="selenium";
		
		String revword="";
		
		String[] words= str.split(" ");
	
		
		for(int i=0;i<words.length;i++) {
			
			if (words[i].equals(wordtoreverse)) {
                words[i] = new StringBuilder(words[i]).reverse().toString();
			//revword=revword+wordtoreverse.charAt(i);
			
		}
		
		

	}
		System.out.println(String.join(" ", words));
}
}
