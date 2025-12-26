package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Numbers {
	public static void main(String args[]) {
	int m[]=new int[10];
	Scanner sc =new Scanner(System.in);
	System.out.println("Enter 10 numbers:");
	for(int i=0;i<m.length;i++) {
	System.out.print("numbers"+(i+1)+":");
		m[i]=sc.nextInt();
	}
	System.out.println("10 numbers are:");
	for(int i=0;i<m.length;i++) {
		System.out.println(m[i]);
	}
	}
}
