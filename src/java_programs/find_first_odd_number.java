package java_programs;

public class find_first_odd_number {

	public static void main(String[] args) {
		int arr[]= {2,4,6,5,7,3,45};
		
		/*
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]%2==1) {
				System.out.println(arr[i]);
				break;
			}
			
			
		}*/
		
		for(int num:arr) {
			if(num%2==1) {
				System.out.println(num);
				break;
		}
				
		}

	}
}


