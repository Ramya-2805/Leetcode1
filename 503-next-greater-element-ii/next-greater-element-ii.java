class Solution {
    public int[] nextGreaterElements(int[] nums) {
      int n=nums.length;
      int[] result=new int[n];
      int[] dup=new int[2*n];
      Arrays.fill(result,-1);
      
      for(int i=0;i<n;i++ ) {
        dup[i]=nums[i];
      }
      for(int i=0;i<n;i++){
        dup[n+i]=nums[i];
      } 
      for(int i=0;i<n;i++){
        boolean nge=false;
        for(int j=i+1;j<2*n;j++){
            if(dup[j]>nums[i]){
                result[i]=dup[j];
                nge=true;
                break;
            }

        }
        if(nge=false){
            result[i]=-1;
        }
      }
      return result;
    }
}