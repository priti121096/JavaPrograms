package inheritance;



	class A{
		int a; int b;
		void add() {
			a=10;b=2;
			System.out.println("addition"+ (a+b));
		}
	}
	class B extends A{
		void sub() {
			System.out.println("substraction"+ (a-b));
		}
	
	}
    class C extends B{
		void mul() {
			System.out.println("multiplication"+ (a*b));
		}
	}
    public class Multilevel_Inheritance {
	public static void main(String[] args) {
		C ref =new C();
		ref.add();
		ref.mul();
		ref.sub();
		

	}

}
