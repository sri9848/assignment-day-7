package com.codegnan.operators;

import java.util.Scanner;

public class positive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		String num=(n>0)?("Positive"):(n==0)?("Zero"):("Negitive");
		System.out.println(num);
	}

}
