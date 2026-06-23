package com.tkam.jun23;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Copy_Content {

	public static void main(String[] args) {
		Student s1=null;
		String file_path="C:\\Users\\rajpa\\Desktop\\file_handling\\demo.txt";
		String copy_file="C:\\Users\\rajpa\\Desktop\\file_handling\\copy.txt";
		FileInputStream fis=null;
		ObjectInputStream ois=null;
		FileOutputStream fos=null;
		ObjectOutputStream oos=null;
		
		
		try {
			fis= new FileInputStream(file_path);
			System.out.println("File opened in reading ..");
			
		 ois = new ObjectInputStream(fis);
		 
		  s1=(Student)ois.readObject();
		
		  
		 System.out.println("reading is done ..");
		 fos= new FileOutputStream(copy_file);
			System.out.println("File opened in writing ..");
			
		 oos = new ObjectOutputStream(fos);
		 
		 oos.writeObject(s1);
		 System.out.println("writing is done ..");
		 
		 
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


