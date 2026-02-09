package Sorting;
import java.util.*;

public class BubbleSort {

	public static void main(String args[])
	{
		Scanner scn=new Scanner(System.in);
		int n=scn.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=scn.nextInt();
		}
		Sorting_num(a,n);
		
	}
	
	public static void Sorting_num(int a[],int n)        //Bubble Sort
	{
		for(int i=n-1;i>=1;i--)
		{
			int didSwap=0;
			for(int j=0;j<i;j++)
			{
				if(a[j]>a[j+1])
				{
					int swap=a[j];
					a[j]=a[j+1];
					a[j+1]=swap;
					didSwap++;
				}
			}
			if(didSwap==0)
				break;
			System.out.println("runs");
		}
		for(int B:a)
		{
			System.out.print(B+" ");
		}
	}
}
