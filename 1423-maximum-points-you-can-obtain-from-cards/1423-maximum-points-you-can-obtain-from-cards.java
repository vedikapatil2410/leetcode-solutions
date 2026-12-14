class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n=cardPoints.length;
        //int total_pts=0;
        //int max=0;
        int currentSum=0;
        for(int i=0;i<k;i++){
           currentSum=currentSum+cardPoints[i];
        }
        
        int max=currentSum;
        
        for(int i=0;i<k;i++){
            currentSum=currentSum-cardPoints[k-i-1]+cardPoints[n-i-1];
            if(currentSum>max){
                max=currentSum;
            }
        }
       return max;
    }
}