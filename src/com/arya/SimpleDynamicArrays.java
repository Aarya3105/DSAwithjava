package com.arya;

import java.util.ArrayList;
import java.util.Collections;

public class SimpleDynamicArrays {

	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<Integer>();
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		Collections.shuffle(num);
		System.out.println(num.size());
		System.out.println(num);
		

	}

}
