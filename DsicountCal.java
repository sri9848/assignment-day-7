package com.codegnan.operators;

import java.util.Scanner;

public class DsicountCal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double app=sc.nextDouble();	
		
		
		
		double dis=(app>=1000)?(app*0.20):
						(app>500&&app<=999)?(app*0.10):(app);
		double total=app-dis;
		System.out.println(total);
		
	}

}
