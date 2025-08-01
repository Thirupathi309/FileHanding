package com.FileiInputSteam;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class StringWords {
	public static void main(String[] args) throws IOException {
		
	File f=new File("Apple.txt");
	if(!f.exists())
		f.delete();
	System.out.println(f.createNewFile());
	 FileInputStream fis=new FileInputStream(f)	;
	  int asciiCode;
	  while((asciiCode=fis.read())!=-1);
	  System.out.println((char)asciiCode);
	}
	
}
	



