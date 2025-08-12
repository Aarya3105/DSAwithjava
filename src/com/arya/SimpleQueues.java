package com.arya;



import java.util.LinkedList;
import java.util.Queue;

public class SimpleQueues {

	public static void main(String[] args) {
		Queue<String> name = new LinkedList<String>();
		name.add("aarya");
		name.add("grace");
		name.add("shrav");
		name.add("sneha");
		System.out.println(name);
		System.out.println(name.peek());
	}

}
