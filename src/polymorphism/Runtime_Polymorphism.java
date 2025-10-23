package polymorphism;

class S1{
	void S1() {
		
	}
	void S1(int a, int b) {
		
	}
	void S1(int b,float d) {
		
	}
}

public class Runtime_Polymorphism {

	public static void main(String[] args) {
		S1 ref = new S1();
		ref.S1();
		ref.S1(20, 30);
		ref.S1(50, 34);
	}

}
