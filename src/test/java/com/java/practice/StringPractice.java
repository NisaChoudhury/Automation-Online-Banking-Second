package com.java.practice;

import java.util.Arrays;

public class StringPractice {
	//what is String = non primitive data type and is a class
	//String name = "sarowar"; //non primitive = lateral ==> pool ==> immutable
	// what is name = variable ==> sarowar
	//when string used by variable = non primitive data type known as Literal
	//Java memory/brain = JVM = Heap & pool
	//Heap = classes ==> value possible to change (mutable)
	//pool = literal ==> value not possible to change (immutable)
	
	int a = 10; // primitive only used as a Literal = pool ==? immutable
	double b = 20; // pool, it's a literal 
	
	//StringPractice obj = new StringPractice(); // obj/reference go to Heap 
	
	//int obj = new int(); //primitive
	//String obj2 = new String(); // non primitive = Class ==> Heap ==> mutable
	
	public void getValue(){
		/*
		String name = "United 007 States of America 2026";
		System.out.println(name.split(" ")[3]);
		System.out.println(name.contains("med"));
		System.out.println(name.equals("USA"));
		System.out.println(name.equalsIgnoreCase("sarowar ahmed"));
		System.out.println(name.length());
		System.out.println(name.charAt(3));
		System.out.println(name.replace("United", "")); 
		System.out.println(name.replaceAll("\\d", ""));
		*/
		/*
		String name = "2023-06-01 - Salary Deposit = $2000";
		System.out.println(name.split("=")[1].replaceAll("\\W", ""));
		System.out.println(name.split("=")[0].split("-")[3].replaceAll("\\s+", ""));
		*/
		String name = "mom";
		/*
		System.out.println(name.split(" "));
		System.out.println(Arrays.toString(name.split(" ")));
		System.out.println(name.length());
		
		int count = 0;
		for (int i = 0;i < name.length(); i++) {
			if(name.charAt(i) == 'e') {
				System.out.println(name.charAt(i)); //one by one all letters
				count++;
			}
		}
		System.out.println("Total e count = " + count);
		*/
		/*
		//negative for loop for reverse string
		for (int i = name.length()-1; i >= 0; i--) {
			System.out.print(name.charAt(i));
		}
		*/
		/*
		String reverseName = "";
		for (int i = name.length()-1; i >= 0; i--) {
			reverseName = reverseName + name.charAt(i);
		}
		System.out.println(reverseName);
		
		if (name.equals(reverseName)) {
			System.out.println("Palindrome = before & after reverse same");
		}
		else {
			System.out.println("Not Palindrome = before & after reverse Not same");
		}
		*/
		
		String name1 = "UNITED STATE OF AMERICA 2026#";
		/*
		System.out.println(name1.replaceAll("\\d", "").replaceAll("\\W", "")); //prints string without spaces, numbers, and special characters
		System.out.println(name1 + "NY"); //add NY
		System.out.println(name1); //immutable
		
		System.out.println(name1.concat("NY")); //add NY
		System.out.println(name1); //immutable
		
		int a = 10;
		System.out.println(a+3);
		System.out.println(a-5);
		System.out.println(a); //immutable
		*/
		/*
		for (int i = 0; i < name1.length(); i++) { //for loop prints each index/characters one by one on every line
			System.out.println(name1.charAt(i));
		}
		*/
		System.out.println(name1.contains("OF"));
	}
	
	public static void main(String[] args) {
		StringPractice sp = new StringPractice();
		sp.getValue();
	}
}
