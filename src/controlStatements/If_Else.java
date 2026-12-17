package controlStatements;

import java.util.Scanner;

public class If_Else {

	public static void main(String[] args) {

		//write a program to check Adult or Minor
		int age = 16;
		if(age>=18) {
			System.out.println("Adult");
		}
		else {
			System.out.println("Minor");
		}
		
	//Write a program if student is passed or fail
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Marks = " );
		int marks= sc.nextInt();
		if(marks>=60) {
			System.out.println("Passed");
		}
		else {
			System.out.println("Fail");
		}
	}

}
