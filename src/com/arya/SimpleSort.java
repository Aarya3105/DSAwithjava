package com.arya;

import java.util.ArrayList;
import java.util.Collections;

public class SimpleSort {

	public static void main(String[] args) {
		ArrayList<String> Studentname = new ArrayList<String>();
		Studentname.add("aarya");
		Studentname.add("rajeev");
		Studentname.add("grace");
		Studentname.add("zoya");
		Studentname.add("sneha");
		System.out.println("before : "+ Studentname);
		
		Collections.sort(Studentname);
		System.out.println("ascending order : "+ Studentname);
		Collections.reverse(Studentname);
		System.out.println("descending order :  "+ Studentname);

	}

}
