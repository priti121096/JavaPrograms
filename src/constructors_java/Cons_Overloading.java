package constructors_java;

class Student {
	int RollNo;
	String name;
	
	Student(){
		this(78);
		System.out.println("default cons");
	}
	
	Student(int RollNO, String name){
		
		System.out.println("roll number and name "+RollNO +name);
	}
	Student(int Class){
		this(4,"test");
		System.out.println("class of student" +Class);
		
	}
}


public class Cons_Overloading {
	

	public static void main(String[] args) {
		//Student s1 = new Student();
		//Student s2 = new Student(7);
		Student s3 = new Student(34,"priti");
		//s3.name("dogi");
		

	}

}
