package BinarySearch;
import java.util.*;

public class UpperBound
{
	public static void main(String[] args)
	{
		Scanner scn=new Scanner (System.in);
		int x=scn.nextInt();
		int[] a= {1,2,3,3,5,8,8,10,10,11};
		int Ubound= UpperBound(a,a.length,x);
		
		System.out.println("Upper bound of the given search element is: "+Ubound);
	}
	
	public static int UpperBound(int[] a,int n,int x)
	{ 
		int ans=n,low=0,high=n-1,mid;
		
		while(low<=high)
		{
			mid=low+(high-low)/2;
			
			if(a[mid]>x)
			{
				ans=mid;
				high=mid-1;                //Upper bound without using recursion
			}
			else
				low=mid+1;;
		}
	
		
		
		return ans;
	}
}
