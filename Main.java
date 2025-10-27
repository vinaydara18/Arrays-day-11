package com.codegnan.arrays;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		//String[] names= {"vinay","dara","name"};
		//System.out.println(names.length);
		/*double[] prices= {10.5,20.7,32.98,967.45,867.97,90};
		System.out.println("print arrays in normal for loop");
		System.out.println(prices.length);
		for(int index=0;index<prices.length;index++) {//0<6
			System.out.println(prices[index]);
		}
		System.out.println("printing elements in enhanced for loop");
		for(double priceList:prices) {
			System.out.println(priceList);
		}*/
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the array size");
		int size=scanner.nextInt();
		int[] numbers=new int[size];//array creation
		System.out.println("Enter Elements of an array:");
		for(int i=0;i<size;i++) {
			numbers[i]=scanner.nextInt();
		}
		
		System.out.println("printing elements in array:");
		for(int number:numbers) {
			System.out.println(+number);
			scanner.close();
		}
	}

}
