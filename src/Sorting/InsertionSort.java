package Sorting;
import java.util.*;

public class InsertionSort
{
	public static void main(String args[])
	{
		Scanner scn=new Scanner(System.in);
		int n=scn.nextInt();
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=scn.nextInt();
		}
		Insertion_Sort(a,n);
		
	}
	public static void Insertion_Sort(int a[],int n)
	{
		for(int i=0;i<n;i++)
		{
			int j=i;
			while(j>0&&a[j-1]>a[j])            //Insertion sort
			{
				int swap=a[j-1];
				a[j-1]=a[j];
				a[j]=swap;
				j--;
			}
		}
		for(int B:a)
		{
			System.out.print(B+" ");
		}
	}
	
}