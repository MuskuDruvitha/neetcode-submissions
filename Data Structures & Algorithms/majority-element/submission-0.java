class Solution {
    public int majorityElement(int[] nums) {
        int el=nums[0];
        int cnt=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==el)
            {
                cnt++;
            }
            else
            {
                cnt--;
                if(cnt==0)
                {
                    el=nums[i+1];
                }
            }
        }
        int cnt1=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==el)
            {
                cnt1++;
            }
        }
        if(cnt1>(nums.length/2))
        {
            return el;
        }
        return -1;
    }
}