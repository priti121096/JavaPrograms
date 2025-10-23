package inheritance;
class A1{

	int a;
	
	A1(int a) {  	
		a=a;	
	}
	
	void method(){
		System.out.println(a);
	}
}
	public class This_keyword {
	public static void main(String[] args) {
		A1 ref =new A1(100);
		ref.method();

	}

}
