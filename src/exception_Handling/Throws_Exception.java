package exception_Handling;

class Throws_Exception {

	public static void Wait() throws InterruptedException {
		
		for(int i=0; i<0; i++) {
			System.out.println(i);
			Thread.sleep(3000);
		}
	}
	
	public static void main(String[] args) throws InterruptedException{
		try {
			Wait();
			System.out.println(10/0);
		} catch (Exception e) {
		
	        System.out.println("exception handles...");
		}
		
		System.out.println("main method ended");
		

	}

}
