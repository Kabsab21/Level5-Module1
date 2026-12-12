package _02_File_Encrypt_Decrypt;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

public class FileDecryptor {
	static /*
	 * Decryption is the process of taking encoded or encrypted text or other data
	 * and converting it back into text that you or the computer can read and understand.
	 *
	 * The shift cipher is decrypted by using using the key and shifting back up,
	 * at the end of our encryption example we had our alphabet as:
	 *
	 * e f g h i j k l m n o p q r s t u v w x y z a b c d
	 *
	 * If we shift it back up by 4 based on the key we used the alphabet is decrypted:
	 *
	 * a b c d e f g h i j k l m n o p q r s t u v w x y z
	 *
	 * "Lipps Asvph" returns to "Hello World"
	 * 
	 * Create a program that opens the file created by FileEncryptor and decrypts
	 * the message, then display it to the user in a JOptionPane.
	 */
	
	String s = "";
	static ArrayList<String> list = new ArrayList<String>();
	static String k = "0";
	
	
	public static void main(String[] args) {
		FileEncryptor obj = new FileEncryptor();
		s = JOptionPane.showInputDialog(null, "enter file URL");
	k =	JOptionPane.showInputDialog(null, "enter key");
		JOptionPane.showMessageDialog(null, "decrypting...");
		
		readfile(list);
//		for(String lis : list) {
//			System.out.println(lis);
//		}
		
		filemaker(list);
		
		
	}
	
	static void filemaker(ArrayList<String> txt) {
		try {
		//	System.out.println(s);
			FileWriter fw = new FileWriter(s, false);

			for (int i = 0; i < txt.size(); i++) {
				fw.write(encrypt(txt.get(i)  )+ '\n');
		//		System.out.println(txt.get(i));
					System.out.println("written successfully");
			}
			//fw.write(k+ '\n');
		

			fw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	static void readfile(ArrayList<String> txt) {
	try {
		///src/_02_File_Encrypt_Decrypt/encryptedfile.txt
		BufferedReader br = new BufferedReader(new FileReader(s));

		String line =  br.readLine();
		
		while (line != null) {
			
		//	System.out.println(line +" readfile method");
			txt.add(line);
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
	
	static String encrypt(String e) {
		 int key = Integer.parseInt(k);
		System.out.println(key);
		System.out.println(e+" before");
		StringBuilder b = new StringBuilder(e);
		for( int i = 0; i < key; i++) {
		
		char s1 = b.charAt(e.length()-1);
		b.deleteCharAt(b.length()-1);
		b.insert(0, s1);
		
			System.out.println(b.toString());
		}
	
		System.out.println(b.toString()+" after");
		
		return b.toString();
	}
}
