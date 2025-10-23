package inheritance;

//super can use for method, variable, constructor
//when method, variable is same in both parent and child class so we use super to differentioate it
class m1{
	
	int a=100; //same variable in child class as well
	void parentclassmethod() {
		a=10;
		System.out.println("parent class " +a);
	}
	
}
class m2 extends m1{
	int a;
	void subclass() {
		a=30;
		System.out.println("subclass class " +a);
		System.out.println("subclass class " +super.a);
		
	}
}
class m3{
	
}
public class SuperKeyword {

	public static void main(String[] args) {
		m2 ref = new m2();
		ref.subclass();

	}

}
