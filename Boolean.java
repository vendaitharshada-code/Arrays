package Array;

import java.util.Scanner;

public class Boolean {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean  b[]=new boolean [5];
		Scanner sc=new Scanner(System.in);
		int count=0;
		System.out.println("Enter 5 boolean values:");
		for(int i=0;i<5;i++)
		{
			b[i]=sc.nextBoolean();
			if(b[i]) {
				count++;
			}
		}
			System.out.println("Number of true values:"+count);
		}
	}
			
			
			
		
