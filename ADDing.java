package Array;

import java.util.Scanner;

public class ADDing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		boolean b[]=new boolean[10];
		boolean result=true;
		System.out.println("Enter 10 boolean values: ");
		for(int i=0;i<10;i++) {
			b[i]=sc.nextBoolean();
			result=result && b[i];
		}
		System.out.println("AND of all values:"+result);
		

	}

}
