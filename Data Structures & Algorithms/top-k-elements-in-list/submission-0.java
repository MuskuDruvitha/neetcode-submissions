class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        ArrayList<Integer> al=new ArrayList<>(hm.keySet());
        int res[]=new int[k];
        al.sort((a,b)->hm.get(b)-hm.get(a));
        for(int i=0;i<k;i++)
        {
            res[i]=al.get(i);
        }
        return res;
    }
}
