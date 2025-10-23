package exception_Handling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class IoException {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		try {
			FileReader file = new FileReader("File.txt");
			System.out.println(file.read());	
		}catch(FileNotFoundException e) {
			System.out.println("exception occurs");
		}
		

	}

}
