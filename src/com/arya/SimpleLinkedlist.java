package com.arya;


import java.util.Collections;
import java.util.LinkedList;

public class SimpleLinkedlist {

	public static void main(String[] args) {
		LinkedList<String> name = new LinkedList<String>();
		LinkedList<Integer> number = new LinkedList<Integer>();
		name.add("aarya");
		name.add("shrav");
		name.add("grace");
		name.add("sneha");
		name.add("saee");

		number.add(10);
		number.add(20);
		number.add(30);
		number.add(50);
		number.add(40);
		
		Collections.shuffle(name);
		System.out.println(name);
		Collections.shuffle(number);
		System.out.println(number);
		
		
		
	}

}
