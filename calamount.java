package com.codegnan.operators;

import java.util.Scanner;

public class calamount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		/*double purchaseamout=sc.nextDouble();
		double dis=(purchaseamout>100)?0.2:(purchaseamout>=50)?0.1:0.0;
		
		double disamount=purchaseamout*dis;
		double reamaing=purchaseamout-disamount;
		double perdic=dis*100;
		System.out.println(""+reamaing);
		System.out.println(disamount);
		*/
		/*
		System.out.println("Enter a marks");
		int marks=sc.nextInt();
		char grade=(marks>=90)?'A':(marks>80 && marks<=89)?'B':(marks>70 && marks<=79)?'C':(marks>60 && marks<=69)?'D':(marks> 50&& marks<=59)?'E':'F';
		System.out.println("Student grade is "+grade);
		*/
		/*
		System.out.println("Enter how many parking hours parked");
		int hours=sc.nextInt();
		
		int total=(hours<=3 && hours>0)?(hours*2):(3*2+(hours-3)*1);
		System.out.println(total);
		*/
		
		System.out.println("Enter the ride of distance ");
		int n=sc.nextInt();
		double total=(n<=2)?(50):(n<=10)?(50+(n-2)*15):(50+(8*15)+(n-10)*10);
		total=(n>20)? total*0.05:total;
		System.out.println(total);
	}

}
