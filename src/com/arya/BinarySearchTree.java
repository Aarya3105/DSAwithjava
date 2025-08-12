package com.arya;

class Node {
	int left,right;
	
	
	Node(int value) {
	   int data = value;
		left = right = (Integer) null;
		}
}
public class BinarySearchTree {
  Node root;
  // Insert method
  void insert(int value) {
	  root = insertRec(root, value);
	   }
  Node insertRec(Node root, int value) {
	  if (root == null) {
		  return new Node (value);
	  }
	  return root;
  }
}
