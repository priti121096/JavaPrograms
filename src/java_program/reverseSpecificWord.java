package java_program;

public class reverseSpecificWord {

    public static void main(String[] args) {
    	
        String str ="Welcome To Selenium";
        String revstr ="";
        String[] splitword = str.split(" ");
        String revword="";
        
        //method 1
       /* for(String word:splitword){
            //String revword="";
            if(word.equals("Selenium")){
                
            for(int i=word.length()-1;i>=0;i--){
                revword=revword+word.charAt(i);
                
            }
            System.out.println("revword " +revword);
            }
           
        }
        if(str.contains("Selenium")) {
        	
        	str=str.replace("Selenium", revword);
        	
        }
        System.out.println(str);
        
        */
        

    }
}
