package Sorting;

public class QuickSort
{
	public static void main(String args[])
	{
		int a[]= {5,3,6,1,4,2,23,1,98,2222,4};
		
		quick_sort(a,0,a.length-1);
		
		for(int b:a)
		{
			System.out.print(b+" ");
		}
		
	}
	
	public static void quick_sort(int[] a,int low,int high)
	{
		if(low<high)
		{
		int parind=partition(a,low,high);
		quick_sort(a,low,parind-1);
		quick_sort(a,parind+1,high);
		}
	}
	
	public static int partition(int[] a,int low,int high)    //quick sort
	{
		int pivot=a[low];
		int i=low;
		int j=high;
		
		while(i<j)
		{
			while(a[i]<=pivot && i<=high-1)
			{
				i++;
			}
			
			while(a[j]>pivot && j>=low+1)
			{
				j--;
			}
			
			if(i<j)
			{
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
		
		int temp=a[low];
		a[low]=a[j];
		a[j]=temp;
		return j;
	}
}