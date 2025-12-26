package Array;

import java.util.Scanner;

public class Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		char c[]=new char[20];
		int alphabet=0,digit=0,symbol=0;
		System.out.println("Enter 20 symbols:");
		for(int i=1;i<20;i++) {
			c[i]=sc.next().charAt(0);
			if(Character.isLetter(c[i]))
				alphabet++;
			else if(Character.isDigit(c[i]))
				digit++;
			else
				symbol++;
				
			
		}
		System.out.println("no. of alphabets:"+alphabet);
		System.out.println("no. of digit:"+digit);
		System.out.println("no. of symbol:"+symbol);
		

	}

}
