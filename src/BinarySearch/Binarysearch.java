package BinarySearch;
import java.util.*;

public class Binarysearch
{
	public static void main(String args[])
	{
		Scanner scn=new Scanner(System.in);
		//Provide target value
		System.out.println("Provide traget value which you want to find");
		int target=scn.nextInt();
		int[] a= {1,4,8,9,12,16,22,34};
		
		int low=0,high=a.length-1;
		
		int find=binarySearch(a,low,high,target);
		System.out.println("we found the element: "+find);
		
	}
	
	public static int BinarySearch(int[] a,int n,int target)
	{
		int low=0,high=n-1,mid;
		while(low<=high)
		{
			mid=(low+high)/2;
			if(a[mid]==target)                      //TC O(log n) and SC O(1)
			{
				return a[mid];
				
			}
			else if(target>a[mid])
			{
				low=mid+1;
			}
			else
				high=mid-1;
		}
		return -1;
	}
	
	public static int binarySearch(int [] a,int low,int high,int target)
	{
		//Base case: If the search range is invalid, the target is not present
		if(low>high)
			return -1;

		//find the middle value appropriately without overflow
		int mid=(low+high)/2;

		//If the middle element matches the target, returns the middle index
		if(a[mid]==target)
			return a[mid];

		//If target is greater than the middle element , search the right half
		else if(target>a[mid])
			return binarySearch(a,low=mid+1,high,target);

		//If the target is lesser than the middle element , search the left half
		else
			return binarySearch(a,low,high-1,target);	
	}
}




//package BinarySearch;
//
//import java.util.*;
//
//public class Binarysearch {
//
//	public static void main(String[] args) {
//		// 
//		
//		Scanner scn=new Scanner(System.in);
//
//		List<Integer> data=new ArrayList<>(Arrays.asList(1,8,2,5,7,6,10));
//		System.out.println("Give which data needs to search in given data:");
//		int n=scn.nextInt();
//		BinarySearch(data,n);
//	}
//	
//	public static void BinarySearch(List<Integer> b,int n)
//	{
//		Collections.sort(b);
//		for(int a:b)
//		{
//			System.out.print(a+" ");
//		}
//		
//	}
//	
//}



