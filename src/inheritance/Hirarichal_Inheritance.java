package inheritance;

class parent{ //in hierarichal inheritance-parents class contains most common code which is used in all subclass
	int a; int b;
	
	void A() {
		System.out.println("parent class");
	}
}
class subclassB extends parent{
	void show() {
		System.out.println("b subclass");
	}
}
class subclassC extends parent{
	void Disp() {
		System.out.println("c subclass");
	}
}

public class Hirarichal_Inheritance {

	public static void main(String[] args) {
	subclassB r1 = new subclassB();
	subclassC r2 = new subclassC();

	r1.show();
	r1.A();
	r2.Disp();
	r2.A();

	}

}
