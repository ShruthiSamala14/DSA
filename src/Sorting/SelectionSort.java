package Sorting;

import java.util.*;

public class SelectionSort {

	public static void main(String[] args) {
	// TODO Auto-generated method stub
	
	Scanner scn=new Scanner(System.in);
	int n=scn.nextInt();
	int a[]=new int[n];
	for(int i=0;i<n;i++)
	{
		a[i]=scn.nextInt();
	}
	for(int i=0;i<=n-1;i++)
	{
		int min=i;
		
		for(int j=i+1;j<=n-1;j++)               //Selection Sort
		{
			if(a[j]<a[min])
			{
			int swap=a[min];
			a[min]=a[j];
			a[j]=swap;
			}
		}
		
	}
	for(int B:a)
	{
		System.out.println(B);
	}

}

}

