package com.java.assenment;

	import java.io.BufferedReader;
	import java.io.FileReader;
	import java.io.IOException;

	public class FileWordCounter {
	    static String path = "C:\\Users\\thiru\\Music\\Downloads\\core java.txt";

	    public static void main(String[] args) {
	        int charCount = 0;
	        int wordCount = 0;
	        int lineCount = 0;

	        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
	            String currLine;

	            while ((currLine = br.readLine()) != null) {
	                lineCount++;
	                
	                // Split words based on spaces
	                String words[] = currLine.trim().split("\\s+"); 
	                
	                wordCount += words.length;
	                
	                for (String word : words) {
	                    charCount += word.length();
	                }
	            }

	            System.out.println("Lines: " + lineCount);
	            System.out.println("Words: " + wordCount);
	            System.out.println("Characters: " + charCount);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}



