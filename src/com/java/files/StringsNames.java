package com.java.files;

import java.io.File;
import java.util.Arrays;

public class StringsNames {
	public static void main(String[] args) {
		File f=new File("D:\\V_Talent Software\\JAVA ONLINE CLASS\\Strings\\src\\Strings_Programs");
//		String list[]=f.list();
//		for(String name:list) {
//			System.out.println(name);
//		}
		
		
		System.out.println(Arrays.toString(f.list()));
	}

}
