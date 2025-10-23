package java_programs;

public class Array_prg3 {

	public static void main(String[] args) {


	int[] arr= {10,20,50,30,60,10};
	
	int largest =arr[0];
	int smallest=arr[0];
	/*
	for(int i=1;i<arr.length;i++) {
		
		if(arr[i]>largest) {
			
			largest=arr[i];
		
		}else if(arr[i]<arr[0]) {
			
			smallest=arr[i];
			}
		
	}
	System.out.println(largest);
	System.out.println(smallest);
	}*/

	//using for each
	
	for(int i:arr) {
		if(i>largest) {
			
			largest=i;
		
		}else if(i<arr[0]) {
			
			smallest=i;
			}
	}
	System.out.println(largest);
	System.out.println(smallest);
}
}
