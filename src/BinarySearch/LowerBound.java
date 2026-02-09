package BinarySearch;
import java.util.*;

public class LowerBound
{
	public static void main(String args[])
	{
		Scanner scn=new Scanner(System.in);
		System.out.println("Provide the number which you want to get the smallest index");
		int x=scn.nextInt();
		
		int[] a={1,2,3,3,5,8,8,10,11};
		
		int low=0,high=a.length-1,ans=a.length;
		
		int lbound=LowerBound(a,low,high,x,ans);
		
		System.out.println("Lower bound: "+lbound);
	}
	
	public static int LowerBound(int[] a,int low, int high,int x,int ans)
	{
		
		if(low>high)
			return ans;
		
		int mid=low+(high-low)/2;
		
		if(a[mid]>=x)
			return LowerBound(a,low,mid-1,x,mid);    //Lower Bound Using recursion
		else
			return LowerBound(a,mid+1,high,x,ans);
		
		
		
	}
}