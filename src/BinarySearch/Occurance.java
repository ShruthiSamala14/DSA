package BinarySearch;
import java.util.*;

public class Occurance
{
	public static void main(String[] args)
	{
		Scanner scn=new Scanner(System.in);
		int n=scn.nextInt();
		
		int a[]= {1,2,3,4,4,4,4,4,4};
		
		int[] b=new int[2];
		
		b=SearchRange(a,a.length,n);
		
		for(int m:b)
		{
			System.out.println(m);
		}
		
	}
	
	public static int[] SearchRange(int[] a,int n,int target)
	{
		int firstOcc=Occurance(a,n,target,true);
		int lastOcc=Occurance(a,n,target,false);
		
		return new int[]{firstOcc,lastOcc};
	}
	
	public static int Occurance(int[] a,int n,int target,boolean isFirst)
	{
		int val=-1;
		
		int low=0,high=n-1,mid;
		
		while(low<=high)
		{
			mid=low+(high-low)/2;
			
			
				if(a[mid]==target)
				{
					val=mid;
					if(isFirst)
					{
						high=mid-1;
					}
					else
					{
						low=mid+1;
					}
				}
				
				else if(a[mid]<target)
				{
				 	low=mid+1;
				}
				else
					high=mid-1;
				
			}
	
		return val;
	}
	
	
}
