class Solution {
    public int subarraysWithKDistinct(int[] nums, int k)
    {
        return atMost(nums,k) - atMost(nums,k-1);
    }  

    private int atMost(int[] nums,int k)
    {
        HashMap<Integer,Integer>mp = new HashMap<>();

        int left=0;
        int cnt=0;

        for(int r=0;r<nums.length;r++)
        {
            mp.put(nums[r],mp.getOrDefault(nums[r],0)+1);

            while(mp.size() > k)
            {
                mp.put(nums[left],mp.get(nums[left])-1);

                if(mp.get(nums[left]) ==0)
                {
                    mp.remove(nums[left]);
                }
            
            left++;
            }
            cnt += r-left+1;
        }
        return cnt;
    }
}

// okay 100%
// chatgpt own