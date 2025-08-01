package com.java.assenment;
		import java.io.*;

		public class MergeFiles {
		    public static void main(String[] args) {
		        // Define file paths
		        String file1 = "C:\\Users\\thiru\\Music\\Downloads\\file1.txt";
		        String file2 = "C:\\Users\\thiru\\Music\\Downloads\\file2.txt";
		        String mergedFile = "C:\\Users\\thiru\\Music\\Downloads\\mergedFile.txt";

		        // Check if files exist before proceeding
		        if (!new File(file1).exists()) {
		            System.out.println("Error: " + file1 + " not found!");
		            return;
		        }
		        if (!new File(file2).exists()) {
		            System.out.println("Error: " + file2 + " not found!");
		            return;
		        }

		        // Call the merge function
		        mergeFiles(file1, file2, mergedFile);
		    }

		    public static void mergeFiles(String file1, String file2, String outputFile) {
		        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))) {
		            writeFileContent(file1, writer);
		            writeFileContent(file2, writer);
		            System.out.println("Files merged successfully into " + outputFile);
		        } catch (IOException e) {
		            System.out.println("An error occurred while merging files.");
		            e.printStackTrace();
		        }
		    }

		    public static void writeFileContent(String filePath, BufferedWriter writer) throws IOException {
		        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
		            String line;
		            while ((line = reader.readLine()) != null) {
		                writer.write(line);
		                writer.newLine(); // Ensure lines are separated properly
		            }
		        }
		    }
		}
