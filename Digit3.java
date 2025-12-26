package Array;

import java.util.Scanner;

public class Digit3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int h[]=new int [5];
		int count=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers:");
		for(int i=0;i<h.length;i++) {
			h[i]=sc.nextInt();
		}
		for(int i=0;i<h.length;i++) {
			if(h[i]>=100&&h[i]<=999) {
				System.out.println(h[i]);
				count++;
			}
		}
			System.out.println(count);
		}
}
	


