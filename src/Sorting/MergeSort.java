package Sorting;
import java.util.*;

public class MergeSort
{
	public static void main(String args[])
	{
		Scanner scn=new Scanner(System.in);
		//Read number of elements
		int n=scn.nextInt();
		ArrayList<Integer> a=new ArrayList<>();
		//Read an array elements
		for(int i=0;i<n;i++)
		{
			a.add(scn.nextInt());
		}
		// Perform merge sort
		Merge_Sort(a,0,n-1);
		//Print sorted array
		for(int b:a)
		{
			System.out.print(b+" ");
		}
	}
	// Recursive merge sort function
	public static void Merge_Sort(ArrayList<Integer> a,int low,int high)
	{
		if(low>=high)
			return;
		int mid=(low+high)/2;
		Merge_Sort(a,low,mid);
		Merge_Sort(a,mid+1,high);
		Merge(a,low,mid,high);
		
	}
	// Merge two sorted subarrays: a[low...mid] and a[mid+1...high]
	public static void Merge(ArrayList<Integer> a,int low,int mid,int high)                  //Merge Sort
	{
		ArrayList<Integer> num=new ArrayList<Integer>();
		int left=low;
		int right=mid+1;
		while(left<=mid&&right<=high)
		{
			if(a.get(left)<=a.get(right))
			{
				num.add(a.get(left));
				left++;
			}
			else
			{
				num.add(a.get(right));                             
			    right++;
			}
		}
		while(left<=mid)
		{
			num.add(a.get(left));
			left++;
		}
		while(right<=high)
		{
			num.add(a.get(right));
			right++;
		}
		for(int i=low;i<=high;i++)
		{
			 a.set(i, num.get(i - low));
		}
		
	}
}

