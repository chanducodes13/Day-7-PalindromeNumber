package com.codegnan.controlstatements;

import java.util.Scanner;

public class ReverseNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int number = sc.nextInt();
		int originalnumber=number;
		int reversednumber=0;
		while(number!=0) {
			int reminder=number%10;
			reversednumber=reversednumber*10+reminder;
			number/=10;
		}
		System.out.println("reversed of a given num is"+ originalnumber+"="+reversednumber);
		sc.close();
	}
  
}
