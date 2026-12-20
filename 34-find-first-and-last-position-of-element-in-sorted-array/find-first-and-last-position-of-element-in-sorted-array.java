class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int [] arr=new int[2];
        arr[0]=binarySearch(nums,target,true);
        arr[1]=binarySearch(nums,target,false);
        return arr;
        }
        public int binarySearch(int[] nums,int target, boolean isLeft){
             int n=nums.length;
             int index=-1;
             int left=0;
             int right=nums.length-1;
             while(left<=right){
                int mid=(left+right)/2;
                if(nums[mid]>target){
                    right=mid-1;
                }
                else if(nums[mid]<target){
                    left=mid+1;
                }
                else{
                    index=mid;
                    if(isLeft==true){
                        right=mid-1;
                    }
                    else{
                        left=mid+1;
                    }
                }
             }
             return index;
        }
}
