package com.arya;
 
public class Question_4 {
 public static void main (String[] args) {
	 int[] numbers = { 5,6,7,8,9,10};
	 int max = numbers [0];
for (int i = 1; i< numbers.length; i++) {
	if ( numbers[i] > max ) {
		max = numbers[i];
	}
	System.out.println(" the largest number in an array"+max);
}
	 
 }
}
