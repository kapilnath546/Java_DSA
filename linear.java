
import java.util.Scanner;

public class linear
{
    public static void main(String[] args) 
    {
        int nums[]={2,3,5,7,11};
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter element to search");
        int var = sc.nextInt();
        
        int target=var;

        int result1=LinearSearch(nums,target);
        int result2=BinarySearch(nums,target);

        if(result1!=-1)
        System.out.println("Element found at index : "+result1+" using linear search");
        else
        System.out.println("Element not found using linear");

        if(result2!=-1)
        System.out.println("Element found at index : "+result2+" using binary search");
        else
        System.out.println("Element not found using binary");
    }

    public static int LinearSearch(int[] nums, int target)
    {
        for(int i=0;i<nums.length;i++)
        {
            if (nums[i]==target)
            return i;
        }
        return -1;

    }
    public static int BinarySearch(int[] nums, int target) 
    {
        int left=0;
        int right=nums.length - 1;
        while(left<=right)
        {
            int mid=(left+right)/2;
            if (nums[mid]==target)
                return mid;
            else if (nums[mid]<target){
                left=mid+1;
            }
            else
                right=mid-1;
        }
        return -1;
        
    }
}