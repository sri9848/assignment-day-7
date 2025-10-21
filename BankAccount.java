package com.codegnan.operators;

import java.util.Scanner;

public class BankAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int bank=sc.nextInt();
		String data=(bank>=100)?("Good Standing"):(bank>500 && bank<=999)?("Low Balance"):("Account Overdrawn");
		System.out.println(data);
	}

}
