package Array;

import java.util.Scanner;

public class Alternate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n[]=new int[10];
		System .out.println("Enter 10 numbers:");
		for(int i=0;i<n.length;i++) {
			 n[i]=sc.nextInt();
		}
		System.out.println("alternate numbers are:");
		for(int i=1;i<n.length;i+=2) {
			System.out.println(n[i]);
		}

	}

}
