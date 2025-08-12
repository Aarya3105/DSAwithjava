package com.arya;

import java.util.ArrayList;
import java.util.Collections;

public class TTTask01 {

	public static void main(String[] args) {
		ArrayList<String> name = new ArrayList<String>();
		name.add("arya");
		name.add("sneha");
		name.add("shrav");
		name.add("yuvi");
		name.add("panash");
		Collections.shuffle(name);
		System.out.println(name);
	}

}
