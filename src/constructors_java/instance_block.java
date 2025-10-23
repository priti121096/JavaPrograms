package constructors_java;

public class instance_block {
	int a; int b;
	instance_block(){
		a=30; b=40;
		System.out.println("cons" +a +b);
	}
	{
		a=2; b=4;
		System.out.println("instance block" +a +b);
	}

	void instance_block() {
		a=2;b=1;
		System.out.println("method" +a +b);
	}
	public static void main(String[] args) {
		instance_block ref =new instance_block();

		ref.instance_block();
	}

}
