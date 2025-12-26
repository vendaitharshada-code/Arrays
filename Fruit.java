package Array;

import java.util.Scanner;

public class Fruit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String f[]=new String[5];
		System.out.println("Enter 5 fruits name:");
		for(int i=1;i<5;i++) {
			f[i]=sc.next();
			
		}
		System.out.println("fruits in reverse order");
		for(int i=4;i>=0;i--) {
			System.out.println(f[i]);
		}
}}