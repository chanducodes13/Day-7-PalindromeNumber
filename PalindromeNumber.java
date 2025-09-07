package com.codegnan.controlstatements;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter any num");
		int num=sc.nextInt();
		int originalnum=num;
		int reversednum=0;
		while(num !=0) {
			int remainder=num%10;
			reversednum=reversednum*10+remainder;
			num/=10;
		}
			if(originalnum==reversednum) {
				System.out.println("given number is palindrome");
			}else {
				System.out.println("not a palindrome");
			}
		sc.close();
		
	}

}
