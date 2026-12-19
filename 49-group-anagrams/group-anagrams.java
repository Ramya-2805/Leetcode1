class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int n=strs.length;
        HashMap<String,ArrayList<String>> map= new HashMap<>();
        for(String arr:strs){
            char[] str = arr.toCharArray();
            Arrays.sort(str);
            String key =new String(str);
            if(!map.containsKey(key))
             map.put(key,new ArrayList<>());
             map.get(key).add (arr);
        }
        return new ArrayList<>(map.values());
    }
}