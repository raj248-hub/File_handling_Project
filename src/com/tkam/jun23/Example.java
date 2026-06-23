package com.tkam.jun23;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Example {

	public static void main(String[] args) {
		//Student s1=new Student("Raj","rajmail","raj123");
		Student s1=new Student("raj1","raj1mail","raj3");
		String file_path="C:\\Users\\rajpa\\Desktop\\file_handling\\demo.txt";
		
		FileOutputStream fos=null;
		ObjectOutputStream oos=null;
		
		try {
			fos= new FileOutputStream(file_path);
			System.out.println("File opened in writing ..");
			
		 oos = new ObjectOutputStream(fos);
		 
		 oos.writeObject(s1);
		 System.out.println("writing is done ..");
		 
		 oos.close();
		 fos.close();
		 System.out.println("file closed");
		 
		} catch (FileNotFoundException e) {
			System.out.println("file nor found");
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		
	}

}
