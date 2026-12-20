class Solution {
    public int[] nextGreaterElements(int[] nums) {
       int n=nums.length;
     int []dup=new int[2 *n];
     int [] arr=new int[n];
     Arrays.fill(arr,-1);
     for(int i=0;i<n;i++){
        dup[i]=nums[i];
     }
     for(int i=0;i<n;i++){
        dup[n+i]=nums[i];
     }
     for(int i=0;i<n;i++){
        boolean nge=false;
        for(int j=i+1;j<2*n;j++){
            if(dup[j]>nums[i]){
                arr[i]=dup[j];
                nge=true;
                break;
            }
        }
        if(nge==false){
            arr[i]=-1;
        }
     }
     return arr;
     }
}