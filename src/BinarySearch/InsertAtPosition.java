package BinarySearch;
import java.util.*;

public class InsertAtPosition
{
	public static void main(String[] args)
	{
		Scanner scn=new Scanner(System.in);
		System.out.println("Provide the value which you want to insert:");
		int target=scn.nextInt();
		
		int a[]= {1,3,5,6};
		int index=SearchInsert(a,a.length,target);
		System.out.print(index);
		
	}
	
	public static int SearchInsert(int[] a,int n,int target)
	{
		int low=0,high=n-1,mid,ans=n;
		
		while(low<=high)
		{
			mid=low+(high-low)/2;
			
			if(a[mid]==target)
			{
				System.out.println("given target is alreday present in an array at index:");
				return mid;
			}
			else if(a[mid]>target)        //Search insert position
			{
				ans=mid;
				high=mid-1;
			}
			else 
				low=mid+1;
			
		}
		
		return ans;
	}
}

