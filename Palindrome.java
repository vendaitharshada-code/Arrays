package Array;

import java.util.Scanner;

public class Palindrome {

	
		public static boolean isPalindrome(int n) {
			int originalnum=n;
			int reverse=0;
			while(n>0) {
				int digit=n%10;
				reverse=reverse*10+digit;
				n/=10;
			}
			return originalnum==reverse;
			
		}
		public static void main(String[] args) {
			
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of an array:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter array elements:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Palindrome numbers in an array:");
		boolean found=false;
		for(int i=0;i<size;i++) {
			if(isPalindrome(arr[i])) {
				System.out.println(arr[i]);
				found =true;
			}
		}
		if(!found) {
			System.out.println("Palindrome number not found");
		}
				

	}

}
