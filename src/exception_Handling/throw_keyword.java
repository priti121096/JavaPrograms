package exception_Handling;

class throw_keyword {
	
	void div(int a,int b) throws ArithmeticException{
		if(b==0) {
			throw new ArithmeticException();
		}
		else {
				int c=a/b;
				System.out.println(c);
			}
			
		}
		

	public static void main(String[] args) throws ArithmeticException{
		throw_keyword t = new throw_keyword();
		try {
			t.div(20, 0);	
		}catch(Exception e) {
			
		}
		

	}

}
