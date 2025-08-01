package com.exceptionHanding.byfferReader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Demo {
	public static void main(String[] args) throws IOException {
		
		
   FileReader fr=new FileReader("C:\\Users\\thiru\\Music\\Downloads\\core java.txt");
		
   BufferedReader br=new BufferedReader(fr);
   String line=br.readLine();
   while(line!=null) {
	   System.out.println(line);
	   line=br.readLine();  
   }
   br.close();
   fr.close();
		

	}

}
