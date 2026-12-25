class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int prefarr[]=new int[n];
        int suffarr[]=new int[n];
        prefarr[0]=1;
        suffarr[n-1]=1;
        for(int i=1;i<n;i++)
        {
            prefarr[i]=prefarr[i-1]*nums[i-1];    
        }
        for(int i=n-2;i>=0;i--)
        {
            suffarr[i]=suffarr[i+1]*nums[i+1];
        }
        int res[]=new int[n];
        for(int i=0;i<n;i++)
        {
            res[i]=prefarr[i]*suffarr[i];
        }
        return res;
    }
}  
