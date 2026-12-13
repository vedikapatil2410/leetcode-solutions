class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n=nums.length;
        double maxAvg=Integer.MIN_VALUE;
        int sum=0;
        double avg;
        for(int i=0;i<k;i++){
            sum=sum+nums[i];

        }
        maxAvg=(double)sum/k;
        for(int i=k;i<n;i++){
            sum=sum-nums[i-k];
            sum=sum+nums[i];
            avg=(double)sum/k;
            if(avg>maxAvg){
                maxAvg=avg;
            }
        }
        return maxAvg;
    }
}