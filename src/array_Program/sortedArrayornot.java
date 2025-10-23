package array_Program;

public class sortedArrayornot {

	public static void main(String[] args) {
		//get array
		//check element greater than next elemnt
		//and print
		
		int[] arr= {100, 4, 3, 6, 9};
		boolean flag =true;
		
		for(int i=0; i<arr.length-1; i++) {
			
			if(arr[i]>arr[i+1]) {
			flag=false;
				break;
			}
		}
		
			if(flag)
				System.out.println("array is sorted");
			else 
				System.out.println("arry is not sorted");
			}
			
		
		
}


	


