package collections;

import java.util.ArrayList;

public class common_Element {
	public static void main(String[] args) {

	ArrayList<Integer> num = new ArrayList<>();
	num.add(30);
	num.add(10);
	num.add(20);
	num.add(60);
	num.add(90);
	System.out.println("first array" +num);
	
	ArrayList<Integer> num2 = new ArrayList<>();
	num2.add(30);
	num2.add(40);
	num2.add(20);
	num2.add(100);
	num2.add(70);
	System.out.println("second array" +num2);
	
	num.retainAll(num2);
	System.out.println("common elements" + num);
	
	
}
}
