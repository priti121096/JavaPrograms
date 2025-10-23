package java_programs;

public class find_last_odd_number {

	//difference between for and for each
	//for-give index and can go forword and backword flow
	//for each-always go forword direction
	public static void main(String[] args) {
		
		int a[]= {4,5,6,7,8,89,34,55,22};
		int count=0;
		
		for(int i=a.length-1;i>=0;i--) {
			if(a[i]%2==1) {
				System.out.println(a[i]);
				break;
			}
			
			
		}
		
		

	}

}
