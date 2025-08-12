package com.arya;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class SimpleGraphs {
	public static void main(String[] args) {
		Map<String, List<String>> graph = new HashMap<>();
		
		graph.put("city a", Arrays.asList("city b","city c"));
		graph.put("city b", Arrays.asList("city a","city d"));
		graph.put("city c", Arrays.asList("city a"));
		graph.put("city d", Arrays.asList("city d"));
		List<String> cities = new ArrayList<String>(graph.keySet());
		for(int i = 0;i<cities.size();i++) {
			String city=cities.get(i);
			System.out.println(city+" is connected to "+ graph.get(city));
		}
		
	}
	
}
