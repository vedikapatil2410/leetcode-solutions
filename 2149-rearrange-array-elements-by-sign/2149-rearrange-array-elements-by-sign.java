class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[] arr1=new int[n/2];
        int[] arr2=new int[n/2];
        int j=0;
        int k=0;
        for(int i=0;i<n;i++){
            if(nums[i]>0){
                arr1[j]=nums[i];
                j++;
            }
            else if(nums[i]<0){
                arr2[k]=nums[i];
                k++;
            }
        }
        int i1=0;
        int k1=0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                nums[i]=arr1[i1];
                i1++;
            }
            else if(i%2!=0){
                nums[i]=arr2[k1];
                k1++;
            }
        }
        return nums;
    }
}