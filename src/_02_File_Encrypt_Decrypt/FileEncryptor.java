package _02_File_Encrypt_Decrypt;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class FileEncryptor {
	static /*
	 * Encryption is the process of encoding a message or information
	 * in such a way that only authorized parties can access it and
	 * those who are not authorized cannot.
	 *
	 * A simple shift cipher works by shifting the letters of a message
	 * down based on a key. If our key is 4 then:
	 * 
	 * a b c d e f g h i j k l m n o p q r s t u v w x y z
	 * 
	 * becomes:
	 *
	 * e f g h i j k l m n o p q r s t u v w x y z a b c d
	 * 
	 * "Hello World" changes to "Lipps Asvph"
	 *
	 * Create a program that takes a message and a key from the user.
	 * Use the key to shift each letter in the users input and save the final result to a file.
	 */
	
	String s = "";
	static ArrayList<String> list = new ArrayList<String>();
	
	
	public static void main(String[] args) {
		FileEncryptor obj = new FileEncryptor();
		s = JOptionPane.showInputDialog(null, "enter file URL");
	//	JOptionPane.showInputDialog(null, "enter key");
		JOptionPane.showMessageDialog(null, "encrypting...");
		readfile(list);
		System.out.println(list.toString());
		filemaker(list);
		
		
	}
	
	static void filemaker(ArrayList<String> txt) {
		try {
			FileWriter fw = new FileWriter(s, false);

			for (int i = 0; i < txt.size(); i++) {
				fw.write(txt.get(i) + '\n');
					System.out.println("written successfully");
			}

		

			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	static void readfile(ArrayList<String> txt) {
	try {
		BufferedReader br = new BufferedReader(new FileReader(s));

		String line = br.readLine();
		txt.add(line);
		while (line != null) {
			
			System.out.println(line);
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
