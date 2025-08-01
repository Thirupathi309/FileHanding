package com.java.files;

import java.io.File;
import java.io.IOException;

public class InsideFile {
	public static void main(String[] args) throws IOException {
		File f=new File("Data,Tony txt");
		    f.createNewFile();
	}

}
