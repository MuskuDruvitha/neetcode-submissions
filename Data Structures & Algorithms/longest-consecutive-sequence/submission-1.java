class Solution {
    public int longestConsecutive(int[] nums) {
        int maxlen=0;
        HashMap<Integer,Integer>hm= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hm.put(nums[i],i);
        }
        ArrayList<Integer> al=new ArrayList<>(hm.keySet());
        for(int i=0;i<al.size();i++)
        {
            int el=al.get(i);
            if(!hm.containsKey(el+1))
            {
                int cnt=1;
                while(hm.containsKey(el-1))
                {
                    cnt=cnt+1;
                    el=el-1;
                }
                maxlen=Math.max(maxlen,cnt);
            }
        }
        return maxlen;
    }
}
