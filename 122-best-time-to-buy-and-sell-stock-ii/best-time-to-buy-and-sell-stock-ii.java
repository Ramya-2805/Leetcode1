class Solution {
    public int maxProfit(int[] nums) {
      int n=nums.length;
      int count=0;
      for(int i=0;i<n-1;i++){
        if(nums[i]<nums[i+1]){
            count+=nums[i+1]-nums[i];
        }
      }
     
      return count;
    }
}
