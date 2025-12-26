package Array;

import java.util.Scanner;

public class VowelConsonent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String  str=sc.next();
		 str=str.toLowerCase();
		 char[]arr=str.toCharArray();
		 int VowelCount=0,ConsonentCount=0;
		 for(char ch:arr) {
			 if(ch>='a'&&ch<='z') {
				 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
					 VowelCount++;
				 }
				 else {
					 ConsonentCount++;
				 }
			 }
		 }
		 System.out.println("total vowels:"+VowelCount);
		 System.out.println("total consont:"+ConsonentCount);

	}

}
