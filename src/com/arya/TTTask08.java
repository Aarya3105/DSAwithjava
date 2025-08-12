package com.arya;

import java.util.LinkedList;

public class TTTask08 {

	public static void main(String[] args) {
		LinkedList<String > color = new LinkedList<String>();
		color.add("green");
		color.add("yellow");
		color.add("red");
		color.add("orange");
		System.out.println(color);
		color.add("blue");
		System.out.println("after adding : "+ color);
	}

}
