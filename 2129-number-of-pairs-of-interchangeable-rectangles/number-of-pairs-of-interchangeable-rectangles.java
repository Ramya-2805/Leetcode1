class Solution {
    public long interchangeableRectangles(int[][] rectangles) {
        int n=rectangles.length;
        long count=0;
        HashMap <Double,Integer>map=new HashMap<>();
        for(int i=0;i<n;i++){
             double ratio1=(double)rectangles[i][0]/rectangles[i][1];
            if(map.containsKey(ratio1)){
                count+=map.get(ratio1);
            }
            map.put(ratio1,map.getOrDefault(ratio1,0)+1);
        }

    
    return count;
}
}