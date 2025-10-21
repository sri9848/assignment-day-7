package com.codegnan.operators;

import java.util.Scanner;

public class TaxbasedIncome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double  salary=sc.nextDouble();
		double tax=(salary<300000)?(salary*0.05):(salary>300000&&salary<=1000000)?(salary*0.10):(salary*0.15);
		double total=salary-tax;
		double additional=(salary>2000000)?(0.01*salary):(total);
		double ssss=additional;
		//double ss=ssss+additional;
		 //additional +=additional;
		System.out.println(tax);
	}

}
