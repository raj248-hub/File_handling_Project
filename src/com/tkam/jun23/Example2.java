package com.tkam.jun23;

import java.io.FileNotFoundException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Example2 {

	public static void main(String[] args) {
		//Student s1=new Student("Raj","rajmail","raj123");
		Student s1=null;
		String file_path="C:\\Users\\rajpa\\Desktop\\file_handling\\demo.txt";
		
		FileInputStream fis=null;
		ObjectInputStream ois=null;
		
		
		try {
			fis= new FileInputStream(file_path);
			System.out.println("File opened in Reading ..");
			
		 ois = new ObjectInputStream(fis);
		 
		  s1=(Student)ois.readObject();
		  System.out.println(s1);
		 System.out.println("reading is done ..");
		 
		 ois.close();
		 fis.close();
		 System.out.println("file closed");
		 
		} catch (FileNotFoundException e) {
			System.out.println("file nor found");
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
