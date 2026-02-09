package BinarySearch;
import java.util.*;

public class FloorandCeil
{
	public static void main(String[] args)
	{
		Scanner scn=new Scanner(System.in);
		
		System.out.println("Provoide the target you want to serach in the given array");
		int target=scn.nextInt();
		int a[]= {1,2,3,4,6,7,8,9,10};
		floorAndCeil(a,a.length,target);
	}
	
	public static void floorAndCeil(int[] a,int n,int target)
	{
		int low=0,high=n-1,mid,floor=-1,ceil=-1;
		
		while(low<=high)
		{
			mid=low+(high-low)/2;
			
			if(a[mid]==target)
			{
				floor=mid;
				ceil=mid;
				break;
			}
			
			else if(a[mid]<target)       //Floor and ceil may be not correct code
			{
				low=mid+1;
				floor=mid;
			}
			else
			{
				high=mid-1;
				ceil=mid;
			}
		}
		
		System.out.println("floor and ceil of target value is:"+floor+":"+ceil);
	}
}
