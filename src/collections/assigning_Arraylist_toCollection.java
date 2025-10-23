package collections;

import java.util.ArrayList;
import java.util.Collection;

public class assigning_Arraylist_toCollection {

	public static void main(String[] args) {
		Collection list = new ArrayList();
		//using this we can access method specific to collection 
		//this will restrict you using method of child class 
		
		list.add("Arun");  //method from collection only
		//list.add(1, "Tarun"); //method from child cant access
	}

}
