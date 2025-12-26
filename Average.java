package Array;

import java.util.Scanner;

public class Average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of an array:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter array elements:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
			
		}
		int sum=0;
		double avg=0;
		for(int i=0;i<size;i++) {
			sum+=arr[i];
			avg=sum/size;
		}
		System.out.println("average is:"+avg);

	}

}
