package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of an array:");
		int size=sc.nextInt();
		int arr[]=new int [size];
		System.out.println("Enter"+size+"numbrs:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
			
		}
//		Arrays.sort(arr);
//		System.out.println("After sorting array is:"+Arrays.toString(arr));
		int largest=arr[0];
		int smallest=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>largest) {
				largest=arr[i];
			}
			else if(arr[i]<smallest) {
				smallest=arr[i];
			}
		}
		System.out.println("largest element in an array is:"+largest);
		System.out.println("Smallest element in an array is:"+smallest);

	}

}
