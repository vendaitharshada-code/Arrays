package Array;

import java.util.Scanner;

public class Even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner (System.in);
		
		int h[]=new int [10];
		int count=0;
		
		System.out.println("Enter 10 numbers:");
		for(int i=0;i<10;i++) {
			h[i]=sc.nextInt();
		
		if(h[i]%2==0) {
			count++;
		}
		}
		System.out.println("Even numbers in above 10 numbers are:");
		for(int i=0;i<10;i++) {
			if(h[i]%2==0) {
		
			System.out.println(h[i]);
		}

	}
		System.out.println("Even numbers in above 10 numbers are:"+count);}}
		


