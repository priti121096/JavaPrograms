package inheritance;

class p1{
	
	p1(){  //default constr
		System.out.println("default");
	}
	p1(int a){
		this();
		System.out.println("parameterized cons" +a);
	}
}

public class This_keywordInCons {

	public static void main(String[] args) {
		p1 ref = new p1(100);
		

	}

}
