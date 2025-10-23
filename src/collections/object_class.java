package collections;

import java.util.ArrayList;

public class object_class {

	public static void main(String[] args) {
	
		//using aarytype as Object[] we can add different type of values like int,string
		//Object is a parent class of all classes
		//by default array is homogenetous but using Object[] it can be heterogeneous
	    //array can have primitive data type , wrapper class and other class
		//in arraylist -only deal with classes
	
		
		//e.g int[] a = {1,2,3, "abc"};
		Object[] a = {1,2,3,"abc"};
		
		//in case of arraylist and other collection frmaework it is heterogenous
		
		/*ArrayList list = new ArrayList();
		list.add("Varun");
		list.add(9);
		list.add(true);
		*/
		//in obove array list we can add any type of value if user want to add spacific type 
		//of vaulue in collection the need to use generics method
		
		ArrayList<String> names = new ArrayList();
		names.add("Varun");
		names.add("Tarun");
		names.add("ppriti");
		
		String my_Name = names.get(2);
		System.out.println(my_Name);
		
		ArrayList<Integer> age = new ArrayList(); //if you add Object(wrapper)class  as generic type then all type of values allowd
		//cannot add primitive datatype as in wrapper class
		//its not mandatory to provide generic type at object side "new ArrayList<>()"
		age.add(30);
		age.add(20);
		age.add(3);
		
		Integer my_age = age.get(2);
		System.out.println(my_age);
		
		age.clear();
	
		boolean check_Status = age.isEmpty();
		System.out.println(check_Status);
	}

}
