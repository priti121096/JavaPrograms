package constructors_java;

public class Default_cons {
	
	int a; int b;
	//java automatically call default cons if we cannot create it and take values of variable by default
	/*Default_cons(){
		System.out.println("default cons");
	}*/
	void Default_cons() {
		System.out.println("methos with same class name" +a +b);
	}

	public static void main(String[] args) {
		Default_cons ref = new Default_cons(); //cons call when obj create for that class
		ref.Default_cons(); //method call when it calls using ref of object
	}

}
