package com.java.files;

import java.io.File;
import java.io.IOException;

public class CreatingFile {
	public static void main(String[] args) throws IOException {
		File f=new File("Tont.txt");
		System.out.println(f.createNewFile());
		
	}

}
