package Array;

import java.util.Scanner;

public class Sumofelement {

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
		int sub=arr[0];
		int mul=1;
		double div=arr[0];
		for(int i=0;i<size;i++) {
			
			sum+=arr[i];
			
			mul*=arr[i];
			if(i>0) {
				sub-=arr[i];
				if(arr[i]!=0) {
					div/=arr[i];
					}else {
						System.out.println("cannot divide by zero");
				}
			}
			}
	
		System.out.println("Sum of an array elements is:"+sum);
		System.out.println("Sub of an  array elements is:"+sub);
		
		System.out.println("Multiplication  of an array elements is:"+mul);
		
		System.out.println("Division of an array elements is:"+div);
		

	

}
}