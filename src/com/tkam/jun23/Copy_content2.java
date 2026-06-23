package com.tkam.jun23;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Copy_content2 {

	public static void main(String[] args) {
		String file_path="C:\\Users\\rajpa\\Desktop\\file_handling\\demo.txt";
		String copy_file="C:\\Users\\rajpa\\Desktop\\file_handling\\copy.txt";
		FileInputStream fis=null;
		
		FileOutputStream fos=null;
		
		
		try {
			fis= new FileInputStream(file_path);
			System.out.println("File opened in reading ..");
			fos= new FileOutputStream(copy_file);
			int data;
			while((data=fis.read())!=-1) {
				fos.write(data);
			}
			
			System.out.println("data copied...");
			
		 fos.close();
		 fis.close();
		 
		 System.out.println("file closed");
		 
		} catch (FileNotFoundException e) {
			System.out.println("file nor found");
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
		
	}

	}


