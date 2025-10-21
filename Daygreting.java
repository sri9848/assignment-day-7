package com.codegnan.operators;

import java.util.Scanner;

public class Daygreting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter hours 1 to 24");
		int greeting=sc.nextInt();
		String greet=(greeting>=5 && greeting<=12)?("Good Morning"):
			(greeting>=12 && greeting<=15)?("Good Afternoon"):(greeting >16 && greeting <=19)?("Good Evening"):("Good Night");
		System.out.println(greet);

	}

}
