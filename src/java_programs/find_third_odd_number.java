package java_programs;

public class find_third_odd_number {

	public static void main(String[] args) {
		
		int a[]= {3,5,6,7,8,13,67,88,90};
		int count=0;
		
		for(int i=0; i<a.length;i++) {
			
			if(a[i]%2==1) {
				count++;
				//System.out.println(a[i]);
				
			}
			if (count==3) {
			System.out.println(a[i]);
			break;
			}
			
		}

	}
}


