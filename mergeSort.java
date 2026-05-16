
public class mergeSort
{
    public static void main(String[] args) 
    {
        int nums[]= {6,5,2,8,9,4};
        int size=nums.length;
        
        System.out.println("Before sorting");

        for (int n:nums)
        System.out.print(n+" ");

        mergeSort(nums,0,size-1);


        System.out.println();
        System.out.println("After sorting");
        for (int n:nums)
        System.out.print(n+" ");
    }

    private static void mergeSort(int[] nums, int l, int r) 
    {
        if(l<r)
        {
            int mid=(l+r)/2;
            mergeSort(nums, l, mid);
            mergeSort(nums, mid+1, r);

            merge(nums,l, mid, r);
        }
    }

    private static void merge(int[] nums, int l, int mid, int r) 
    {
        int n1=mid-l+1;
        int n2=r-mid;
        int larr[]=new int[n1];
        int rarr[]=new int[n2];
        for (int x=0;x<n1;x++)
        {
            larr[x]=nums[x+l];
        }
        for (int x=0;x<n2;x++)
        {
            rarr[x]=nums[mid+1+x];
        }

        int i=0;
        int j=0;
        int key=l;
        while(i<n1 && j<n2)
        {
            if(larr[i]<=rarr[j])
            {
                nums[key]=larr[i];
                i++;
            }
            else{
                nums[key]=rarr[j];
                j++;
            }
            key++;
        }

        while(i<n1)
        {
            nums[key]=larr[i];
            i++;
            key++;
        }
        while(j<n2)
        {
            nums[key]=rarr[j];
            j++;
            key++;
        }


    }
    
}