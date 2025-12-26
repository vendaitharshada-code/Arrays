package Array;

import java.util.Arrays;
import java.util.Scanner;

public class SecondSmallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of an array:");
		int size=sc.nextInt();
		int arr[]=new int [size];
		System.out.println("Enter"+size+"numbers:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		Arrays.sort(arr);
		System.out.println("Array after sorting:"+Arrays.toString(arr));
		int SecondSmallest=arr[1];
		int SecondLargest=arr[size-2];
		System.out.println("Second smallest element is:"+SecondSmallest);
		System.out.println("Second Largest element is:"+SecondLargest);

	}
	

}
