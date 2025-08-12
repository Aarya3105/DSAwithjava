package com.arya;

import java.util.ArrayList;

import java.util.Collections;

public class Task001 {

	public static void main(String[] args) {
		ArrayList<String > students =new ArrayList<String>();
		students.add("arun");
		students.add("shreya");
		students.add("arya");
		students.add("sneha");
		students.add("grace");
		Collections.reverse(students);
		System.out.println(students);
		

	}

}
