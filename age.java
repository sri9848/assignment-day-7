package com.codegnan.operators;

import java.util.Scanner;

public class age {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the age");
		int old=sc.nextInt();
		String age=(old<12)?("Child"):(old>=12 && old<19)?("Teenager"):(old>=20&&old<64)?("Adult"):(old>=65)?("Senior"):("Invalid");
		System.out.println(age);
	}

}
