package type_Casting;

//upcasting- conevrt values small to higher e.g low --> high int-->long

//downcasting- conevrt values high to low high-->low double-->float

//rules of typecasting
//rule 1: check conversion is valid or not
//cat ct = cat(an); there should have some relationship with cat and an(child/parent, parent/child)

//rule2: check assignment valid or not
//Cat ct = (Cat) an; //(C) must be same or child of (A)
//A   B     C     D

//rule 3:Animal an = new Dog(); --Dog() --> undelying object
//Cat ct = (Dog) an;
//A   B     C    D   //underlying object must be same as D or child of C
class Animal{
	
}
class Dog extends Animal{
	
}
class Cat extends Animal{
	
}

public class Up_down_casting {

	public static void main(String[] args) {
		//Animal an = new Dog();
		//Cat ct = (Cat) an; --valid rule 1
		
		//Dog dg = new Dog();
		//Cat ct = (Cat) dg;  --invalid rule (no relation between dg and cat)
		
		//Animal an = new Dog();
		//Cat ct = (Cat) an;  --valid rule 2
		
		//Animal an = new Dog();
		//Cat ct = (Dog) an;       --invalid coz dog should be same as ref variable (Cat), we cant store dog in cat
		
		Animal an = new Dog();
		Dog d = (Dog) an;  
		
		
		

	}

}
