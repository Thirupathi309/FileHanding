package com.exceptionHanding.fileWritter;

import java.io.FileWriter;
import java.io.IOException;

public class Program_1 {
	public static void main(String[] args) throws IOException {
		FileWriter fw=new FileWriter("Ram.txt");
		           fw.write("Hi good maoring");
		           fw.write("\n");
		           fw.write("How are you");
		          
		           fw.flush();
		           fw.close();
		           
		    
	
}

}
