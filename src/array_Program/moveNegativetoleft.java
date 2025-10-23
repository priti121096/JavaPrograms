package array_Program;

import java.util.Arrays;

public class moveNegativetoleft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {4, 5, -3, 6, -2}; //output={-3,-2,4,5,6}
		
		//default valuenof int array 0
		//float =0.0
		//string = null
		int[] result = new int[arr.length]; //create new arry with same length of arr
		int index =arr.length-1;
		//int i = 0;
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>0) {
				result[index]=arr[i];
				i--;
				
		}
		
			
		}
		
		//print array directly
		System.out.println(Arrays.toString(result));
	}

}
