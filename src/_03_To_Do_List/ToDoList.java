package _03_To_Do_List;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.text.JTextComponent;

public class ToDoList implements ActionListener {
	/*
	 * Create a program with five buttons, add task, view tasks, remove task, save list, and load list. 
	 *
	 * When add task is clicked:
	 * 		Create a JOptionPane to ask the user for a task and add it to an ArrayList
	 * dd
	 * When the view tasks button is clicked:
	 *		show all the tasks in the list
	 * 
	 * When the remove task button is clicked:
	 * 		Create a JOptionPane to prompt the user for which task to remove and take it off of the list.
	 * dd
	 * When the save list button is clicked:
	 * 		Save the list to a file
	 * dd
	 * When the load list button is clicked:
	 * 		Create a JOptionPane to Prompt the user for the location of the file and load the list from that file
	 * 
	 * When the program starts, it should automatically load the last saved file into the list. 
	 */
	
	ArrayList<String> tasks = new ArrayList<String>();
	JFrame window = new JFrame();
	JPanel panel = new JPanel();
	JButton view = new JButton("VIEW");
	JButton add = new JButton("ADD");
	JButton remove = new JButton("REMOVE");
	JButton save = new JButton("SAVE");
	JButton load = new JButton("LOAD");
	JPanel list = new JPanel();
	JTextArea text = new JTextArea();
	void setup() {
		
		view.addActionListener(this);
		add.addActionListener(this);
		remove.addActionListener(this);
		save.addActionListener(this);
		load.addActionListener(this);
		
		window.add(panel);
		panel.add(add);
		panel.add(remove);
		panel.add(view);
		panel.add(save);
		panel.add(load);
		
	
		
		window.setTitle("TO-DO-LIST");
		
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.pack();
			//list.setSize(500, 500);
		window.setVisible(true);
	}
	
	String print() {
		StringBuilder x = new StringBuilder();
		System.out.println("Array tasks :");
		for(String t : tasks) {
			x.append(t);
			x.append(" ");
		}
		return x.toString();
	}
	void Add() {
		
		String task = JOptionPane.showInputDialog(null, "enter task");
		tasks.add(0, task);
		
		System.out.println("Array tasks :");
		for(String t : tasks) {
			System.out.println(t);
		}
		text.setText("listlist"+print());
		
	}
	
	void View() {
		System.out.println("VIEW");
	}
	
	void Remove() {
		
		String task = JOptionPane.showInputDialog(null, "enter task number");
		
		tasks.remove(tasks.get(Integer.parseInt(task)-1));
		
		System.out.println("Array tasks :");
		for(String t : tasks) {
			System.out.println(t);
		}
		text.setText("listlist"+print());
		window.setVisible(true);
	}
	
	void Save() {
			try {
			
				FileWriter fw = new FileWriter("src/_03_To_Do_List/To-Do-List");

				for (String task : tasks) {
					fw.write(task+'\n');
			
						System.out.println("written successfully");
				}
				fw.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		
	}
	
	void Load() {
		System.out.println("LOAD");
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if( (JButton) e.getSource() == view) {
			View();
		}
		if( (JButton) e.getSource() == add) {
			Add();	
				}
		if( (JButton) e.getSource() == remove) {
			Remove();
		}
		if( (JButton) e.getSource() == save) {
			Save();
		}
		if( (JButton) e.getSource() == load) {
			Load();
		}

	}
}
