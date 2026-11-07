package _01_File_Recorder;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class FileRecorder {
	// Create a program that takes a message from the user and saves it to a file.

	public static void main(String[] args) {

		// uhh get input
		Scanner sc = new Scanner(System.in);
		String ans = "";
		String fle = "";
		ArrayList<String> file = new ArrayList<String>();

		System.out.println("would you like to type up a file, y/n");
		ans = sc.nextLine();

		if (ans.equalsIgnoreCase("yes")) {
			while (!ans.equals("/e")) {
				System.out.println("type line here, /e to exist");
				ans = sc.nextLine();
				if (!ans.equals("/e")) {
					fle = ans;
					file.add(fle);
				}
				

			}
			filemaker(file);
			sc.close();

		} else {
			filemaker(file);
			sc.close();
		}

	}

	static void filemaker(ArrayList<String> txt) {

		// put into file?
		try {
			FileWriter fw = new FileWriter("src/_01_File_Recorder/file.txt", false);

			for (int i = 0; i < txt.size(); i++) {
				fw.write(txt.get(i) + '\n');
			}

			System.out.println("written successfully");

			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// read file?
		try {
			BufferedReader br = new BufferedReader(new FileReader("src/_01_File_Recorder/file.txt"));

			String line = br.readLine();
			while (line != null) {
				System.out.println("printed line: " + line);
				line = br.readLine();
			}

			br.close();
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
