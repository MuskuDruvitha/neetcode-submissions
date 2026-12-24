class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm=new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
            String original=strs[i];
            char[] arr=original.toCharArray();
            Arrays.sort(arr);
            String sorted=new String(arr);
            if(!hm.containsKey(sorted))
            {
                hm.put(sorted,new ArrayList<>());
            }
            hm.get(sorted).add(original);
        }
        return new ArrayList<>(hm.values());
    }
}
