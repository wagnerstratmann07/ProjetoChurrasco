package br.com.unicuritiba.churras.models;
import java.util.ArrayList;

public class Guest {

	private String name;
	private ArrayList<String> items;
	
	public Guest(String name) {
		this.name = name;
	}
	
	public Guest (String name, ArrayList<String> items) {
		
		this.name = name;
		this.items = items;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<String> getItems() {
		return items;
	}

	public void setItems(ArrayList<String> items) {
		this.items = items;
	}
	
	

}

