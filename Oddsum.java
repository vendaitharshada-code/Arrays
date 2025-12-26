package Array;

import java.util.Scanner;

public class Oddsum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n[]=new int [10];
		int sum=0;
		System.out.println("Enter 10 numbers:");
		for(int i=0;i<10;i++) {
			n[i]=sc.nextInt();
			if(n[i]%2!=0) {
				sum+=n[i];
			}
		}
		System.out.println("Sum of odd numbers:"+sum);

	}

}
