public class bubblesort
{
    public static void main(String[] args) 
    {
        int nums[]= {6,5,2,8,9,4};
        int size=nums.length;
        System.out.println("Before sorting");
        for (int n:nums)
        {
            System.out.print(n+" ");
        }

        // sorting -> 
        for (int i=0;i<size;i++)
        {
            for (int j=0; j<size-i-1;j++)
            {
                if(nums[j]>nums[j+1])
                {
                    // swap
                    int temp = 0;
                    temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                    // System.out.println();
                    // System.out.println("After sorting ");
                    for (int n:nums)
                    {
                        System.out.print(n+" ");
                    }
                }
            }
        }







        System.out.println();
        System.out.println("After final sorting");
        for (int n:nums)
        {
            System.out.print(n+" ");
        }
        
    }
}

// public class hello
// {
//     public static void main(String[] args) 
//     {
//         int nums[]= {6,5,2,8,9,4};
//         int size=nums.length;
//         System.out.println("Before sorting");
//         for (int n:nums)
//         {
//             System.out.print(n+" ");
//         }

//         for (int i=0;i<size;i++)
//         {
//             boolean swap=false;
//             for (int j=0;j<size-i-1;j++)
//             {
//                 if(nums[j]>nums[j+1]){
//                 int temp=nums[j];
//                 nums[j]=nums[j+1];
//                 nums[j+1]=temp;
//                 swap=true;
//                 }
//             }
//             if(swap==false)
//             break;
//         }
//         System.out.println();
//         System.out.println("After sorting");
//         for (int n:nums)
//         {
//             System.out.print(n+" ");
//         }
//     }
// }