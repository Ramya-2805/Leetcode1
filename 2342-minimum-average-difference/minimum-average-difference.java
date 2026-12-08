class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        long leftsum=0;
        int answer=0;
        long Mindiff=Long.MAX_VALUE;
        for(int i=0;i<n;i++){
            leftsum+=nums[i];
            long rightsum=total-leftsum;
            long LeftAvg=leftsum/(i+1);
            long rightavg=0;
            if(i!=n-1){
                 rightavg=rightsum/(n-i-1);
            }
            long diff=Math.abs(LeftAvg-rightavg);
            if(diff<Mindiff){
               
                Mindiff=diff;
                 answer=i;
            }
        }
        return answer;
    }

}