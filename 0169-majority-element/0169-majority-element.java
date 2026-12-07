class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        //if(nums[n/2-1]==nums[n/2]){
        return nums[n/2];
        //}
        //return -1;
    }
}