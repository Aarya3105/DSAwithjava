package com.arya;

import java.util.Collections;
import java.util.Stack;



public class Simplestack {

	public static void main(String[] args) {
		Stack<Integer> number = new Stack<Integer>();
		number.push(10);
		number.push(20);
		number.push(30);
		Collections.shuffle(number);
		System.out.println(number);
		System.out.println(number);
		System.out.println(number.peek());
	}

}
