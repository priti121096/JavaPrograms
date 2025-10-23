package java_programs;

public class missing_number {

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,7,8,9,10};
		
		int sum=0;
		
		for(int i=0; i<arr.length;i++) {
			
			sum=sum+arr[i];
		    
		}
		System.out.println(sum);
		
		int sum1=0;
		
		for(int j=1;j<=10;j++) {
			sum1= sum1+j;
			
		}
		System.out.println(sum1);
		int missing_no=sum1-sum;
		
		System.out.println(missing_no);

	}

}
