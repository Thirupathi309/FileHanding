package com.exceptionHanding.fileReader;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Demo {
	public static void main(String[] args) throws IOException {		

		FileReader fr=new FileReader("C:\\Users\\thiru\\Music\\Downloads\\core java.txt"
);
		    int i=fr.read();
		    while(i!=-1) {
		    	System.out.print((char)i);
		    	 i=fr.read();
		    }
		    fr.close();
		
	}

}
